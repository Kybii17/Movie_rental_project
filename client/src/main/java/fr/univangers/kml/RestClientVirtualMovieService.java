package fr.univangers.kml;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import fr.univangers.kml.dto.ClientMovieDto;

import fr.univangers.kml.json.JsonToClientVirtualMovieDtoConversor;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestClientVirtualMovieService implements ClientVirtualMovieService {
    private final static String ENDPOINT_ADDRESS_PARAMETER = "http://localhost:8080/virtual/";
    private String endpointAddress;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void addMovie(ClientMovieDto movie) throws Exception {
        String jsonBody = objectMapper.writeValueAsString(
                JsonToClientVirtualMovieDtoConversor.toObjectNode(movie)
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(getEndpointAddress() + "movie/new"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        validateStatusCode(201, response);
    }

    @Override
    public String findMovieByTitle(String title) throws Exception {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(getEndpointAddress() + "movies?title=" + encodedTitle))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        validateStatusCode(200, response);

        return response.body();
    }

    private synchronized String getEndpointAddress() {
        if (endpointAddress == null) {
            endpointAddress = ENDPOINT_ADDRESS_PARAMETER;
        }
        return endpointAddress;
    }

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
