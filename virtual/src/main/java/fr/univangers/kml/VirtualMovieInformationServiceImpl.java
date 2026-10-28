package fr.univangers.kml;

import fr.univangers.kml.thrift.generated.MovieDto;
import fr.univangers.kml.thrift.generated.MovieService;
import fr.univangers.kml.thrift.generated.ServiceMovieNotFoundException;

import fr.univangers.kml.dto.AddMovieInputDto;
import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.dto.VirtualServiceMovieDto;
import fr.univangers.kml.exceptions.InputValidationException;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

import org.apache.thrift.TException;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.THttpClient;
import org.apache.thrift.transport.TTransport;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;

@SpringBootApplication
@RestController
public class VirtualMovieInformationServiceImpl extends SpringBootServletInitializer implements VirtualMovieInformationService {
    public static void main(String[] args) {
        SpringApplication.run(VirtualMovieInformationServiceImpl.class, args);
    }

    private MovieService.Client getThriftClient() throws TException {
        String url = "http://localhost:8080/thrift/movies";
        TTransport transport = new THttpClient(url);
        TProtocol protocol = new TBinaryProtocol(transport);
        return new MovieService.Client(protocol);
    }

    private void checkInputValid(AddMovieInputDto input) throws InputValidationException {
        if (input.getTitle() == null || input.getTitle().trim().isEmpty()) {
            throw new InputValidationException("Le titre du film est obligatoire");
        } else if (input.getYear() <= 0){
            throw new InputValidationException("L'année du film est obligatoire et doit être valide");
        }

        boolean hasDate = input.getVisualisationDate() != null && !input.getVisualisationDate().trim().isEmpty();
        boolean hasPoints = input.getPoints() != null;

        if (hasDate ^ hasPoints) {
            throw new InputValidationException("Les éléments de visualisationInfo doivent être tous remplis");
        }

        if (hasPoints && (input.getPoints() < 0.0 || input.getPoints() > 10.0)) {
            throw new InputValidationException("Les points doivent être compris entre 0 et 10");
        }
        if (hasDate && !checkDateValid(input.getVisualisationDate())) {
            throw new InputValidationException("Le format de la date est invalide (doit être au format aaaa-mm-jj)");
        }
    }


    @RequestMapping(value="/movie/new", method= RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.CREATED)
    public void addMovie(@RequestBody AddMovieInputDto input) throws InputValidationException, TException {

        checkInputValid(input);

        MovieDto movie = ServicesDtoToVirtualServiceMovieDTO.toMovieDto(input);

        try {
            MovieService.Client client = getThriftClient();
            client.addMovie(movie);

        } catch (TException e) {
            System.err.println("Erreur de communication Thrift lors de l'ajout : " + e.getMessage());
            throw e;
        }
    }

    @RequestMapping(value="/movies", method=RequestMethod.GET)
    public VirtualServiceMovieDto findMovie(@RequestParam(name = "title", defaultValue = "")String title) throws ServiceMovieNotFoundException {
        // Appel Thrift
        MovieDto thriftData = null;

        try {
            MovieService.Client client = getThriftClient();
            thriftData = client.findMovieByTitle(title);

        } catch (ServiceMovieNotFoundException e) {
            throw e;
        } catch (TException e) {
            System.err.println("Erreur réseau Thrift : " + e.getMessage());
            throw new RuntimeException("Erreur interne du serveur");
        }

        MovieInfoDto tmdbData = null;
        try {
            tmdbData = MovieInformationClientFactory.getClient().findMovieInformation(title);
        } catch (MovieInfoNotFoundException e) {
            System.out.println("Info : Aucune donnée TMDB trouvée pour " + title);
        }

        return ServicesDtoToVirtualServiceMovieDTO.ToVirtualServiceMovieDto(thriftData, tmdbData);
    }

    private boolean checkDateValid(String date) {
        if (date == null || date.isEmpty()) return true;

        String DATE_FORMAT = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
        formatter.setLenient(false);

        try {
            formatter.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }


    @ExceptionHandler(DateTimeException.class)
    public ResponseEntity<String> handleDateTimeException(){
        String errorMessage = "Le format de la date est invalide (doit être au format aaaa-mm-jj)";

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorMessage);
    }

    @ExceptionHandler(MovieInfoNotFoundException.class)
    public ResponseEntity<String> handleMovieInfoNotFound() {
        String errorMessage = "Les informations du film sont introuvables sur tmdb";

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorMessage);
    }

    @ExceptionHandler(ServiceMovieNotFoundException.class)
    public ResponseEntity<String> handleServiceMovieNotFound() {
        String errorMessage = "Le film n'existe pas dans la base de données thrift";

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorMessage);
    }

    @ExceptionHandler(InputValidationException.class)
    public ResponseEntity<String> handleInputValidationException(InputValidationException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
    }
}