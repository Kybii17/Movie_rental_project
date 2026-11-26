package fr.univangers.kml;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * HTTP REST client implementation for communicating with VirtualMovieInformationService.
 */
public class RestClientVirtualMovieService implements ClientVirtualMovieService {
    private static final String ENDPOINT_ADDRESS_PARAMETER = "http://localhost:8080/virtual/";
    private String endpointAddress;

    private final HttpClient httpClient = HttpClient.newHttpClient();

    /**
     * Sends an HTTP GET request to retrieve movie details by title.
     *
     * @param title The title of the movie to query
     * @return The response body containing JSON movie details
     * @throws Exception If the request fails or returns a non-200 HTTP status code
     */
    @Override
    public String findMovieByTitle(String title) throws Exception {
        // Encode title to safely handle spaces and special characters in URL query parameters
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(getEndpointAddress() + "movies?title=" + encodedTitle))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        validateStatusCode(200, response);

        return response.body();
    }

    /**
     * Lazily initializes and returns the base endpoint URL.
     *
     * @return The endpoint URL string
     */
    private synchronized String getEndpointAddress() {
        if (endpointAddress == null) {
            endpointAddress = ENDPOINT_ADDRESS_PARAMETER;
        }
        return endpointAddress;
    }

    /**
     * Validates that the HTTP response status matches the expected success code.
     *
     * @param successCode The expected HTTP status code (e.g., 200)
     * @param response The HTTP response to inspect
     * @throws Exception Mapped exception corresponding to the HTTP error status
     */
    private void validateStatusCode(int successCode, HttpResponse<String> response) throws Exception {
        int statusCode = response.statusCode();

        if (statusCode == successCode) {
            return;
        }

        String errorMessage = response.body();

        switch (statusCode) {
            case 400:
                throw new IllegalArgumentException(errorMessage);
            case 404:
                throw new Exception(errorMessage);
            case 409:
                throw new Exception("Conflit : " + errorMessage);
            case 500:
                throw new Exception("Erreur Serveur : " + errorMessage);
            default:
                throw new RuntimeException("Erreur HTTP inattendue (Code " + statusCode + ") : " + errorMessage);
        }
    }
}