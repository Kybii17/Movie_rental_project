package fr.univangers.kml;

import fr.univangers.kml.dto.ClientMovieDto;

import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * Facade providing a unified entry point to the distributed movie system.
 * Hides the routing complexity between the REST Virtual Service (for queries)
 * and the Thrift RPC Service (for adding/updating movies).
 */
public class MovieSystemFacade {
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private static MovieSystemFacade instance;

    private final ClientVirtualMovieService virtualServiceClient;
    private final ClientThriftMovieService thriftServiceClient;

    /**
     * Private constructor initializing the underlying REST and Thrift clients.
     */
    private MovieSystemFacade() {
        this.virtualServiceClient = ClientVirtualMovieServiceFactory.getService();
        this.thriftServiceClient = new ThriftClientMovieServiceImpl();
    }

    /**
     * Returns the singleton instance of the MovieSystemFacade.
     *
     * @return The unique MovieSystemFacade instance
     */
    public static synchronized MovieSystemFacade getInstance() {
        if (instance == null) {
            instance = new MovieSystemFacade();
        }
        return instance;
    }

    /**
     * Retrieves aggregated movie information by querying the REST Virtual Service.
     *
     * @param title The title of the movie to search for
     * @return The raw JSON response string from the Virtual Service
     * @throws Exception If the title is empty or a network/HTTP error occurs
     */
    public String findMovieInformation(String title) throws Exception {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Arguments error : <title> cannot be empty");
        }
        return virtualServiceClient.findMovieByTitle(title);
    }

    /**
     * Validates and adds a new movie directly via the Thrift RPC service.
     *
     * @param movie The ClientMovieDto containing the movie details to add
     * @throws Exception If input validation fails or a Thrift communication error occurs
     */
    public void addMovie(ClientMovieDto movie) throws Exception {
        validateMovieInput(movie);
        thriftServiceClient.addMovie(movie);
    }

    /**
     * Validates all required and optional fields of a ClientMovieDto before transmission.
     *
     * @param input The ClientMovieDto to validate
     * @throws IllegalArgumentException If any field violates business rules
     */
    private void validateMovieInput(ClientMovieDto input) {
        if (input == null) {
            throw new IllegalArgumentException("Movie data is missing");
        }
        if (input.getTitle() == null || input.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Arguments error : <title> is required");
        }
        if (input.getYear() <= 0) {
            throw new IllegalArgumentException("Arguments error : <year> must be a valid positive number");
        }

        boolean hasDate = input.getVisualisationDate() != null && !input.getVisualisationDate().trim().isEmpty();
        boolean hasPoints = input.getPoints() != null;

        // Viewing date and rating must either both be provided or both be omitted
        if (hasDate ^ hasPoints) {
            throw new IllegalArgumentException("Arguments error : <visualisation_date> and <points> must be provided together");
        }
        if (hasPoints && (input.getPoints() < 0.0 || input.getPoints() > 10.0)) {
            throw new IllegalArgumentException("Arguments error : <points> must be between 0 and 10");
        }
        if (hasDate && !isValidDate(input.getVisualisationDate())) {
            throw new IllegalArgumentException("Arguments error : <visualisation_date> must follow yyyy-MM-dd format");
        }
    }

    /**
     * Checks whether a date string strictly adheres to the expected yyyy-MM-dd format.
     *
     * @param date The date string to validate
     * @return true if the date is valid, false otherwise
     */
    private boolean isValidDate(String date) {
        SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
        formatter.setLenient(false);
        try {
            formatter.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}