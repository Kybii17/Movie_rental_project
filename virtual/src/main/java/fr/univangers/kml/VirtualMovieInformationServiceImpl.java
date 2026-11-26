package fr.univangers.kml;

import fr.univangers.kml.thrift.generated.MovieDto;
import fr.univangers.kml.thrift.generated.MovieService;
import fr.univangers.kml.thrift.generated.ServiceMovieNotFoundException;

import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.dto.VirtualServiceMovieDto;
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

/**
 * Spring Boot REST controller exposing the VirtualMovieInformationService.
 * Aggregates personal viewing records from the Thrift RPC service with public metadata from TMDb.
 */
@SpringBootApplication
@RestController
public class VirtualMovieInformationServiceImpl extends SpringBootServletInitializer implements VirtualMovieInformationService {
    /**
     * Entry point for starting the Spring Boot application.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(VirtualMovieInformationServiceImpl.class, args);
    }

    /**
     * Creates and configures a Thrift RPC client connected to the local Thrift servlet.
     *
     * @return An initialized MovieService.Client instance
     * @throws TException If an error occurs while initializing the HTTP transport
     */
    private MovieService.Client getThriftClient() throws TException {
        String url = "http://localhost:8080/thrift/movies";
        TTransport transport = new THttpClient(url);
        TProtocol protocol = new TBinaryProtocol(transport);
        return new MovieService.Client(protocol);
    }

    /**
     * Handles HTTP GET requests to retrieve aggregated information for a given movie title.
     *
     * @param title The title of the movie passed as a query parameter
     * @return A VirtualServiceMovieDto combining Thrift and TMDb data
     * @throws ServiceMovieNotFoundException If the movie is not found in the Thrift service
     */
    @RequestMapping(value = "/movies", method = RequestMethod.GET)
    public VirtualServiceMovieDto findMovie(@RequestParam(name = "title", defaultValue = "") String title) throws ServiceMovieNotFoundException {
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

    /**
     * Maps ServiceMovieNotFoundException to an HTTP 404 Not Found response.
     *
     * @return A ResponseEntity with HTTP 404 status and error message
     */
    @ExceptionHandler(ServiceMovieNotFoundException.class)
    public ResponseEntity<String> handleServiceMovieNotFound() {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Le film n'existe pas dans la base de données thrift");
    }
}