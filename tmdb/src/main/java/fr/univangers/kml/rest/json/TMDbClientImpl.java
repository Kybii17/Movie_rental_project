package fr.univangers.kml.rest.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.kml.MovieInformationClient;
import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;
import fr.univangers.kml.utils.exceptions.ObjectMapperFactory;

import java.net.http.HttpClient;

public class TMDbClientImpl implements MovieInformationClient {
    private static final String API_KEY = "";
    private static final String BASE_URL = "";
    private static final String IMAGE_BASE_URL = "";

    private final HttpClient httpClient;
    private final ObjectMapper mapper;

    public TMDbClientImpl() {
        httpClient = HttpClient.newHttpClient();
        mapper = ObjectMapperFactory.instance();
    }

    @Override
    public MovieInfoDto findMovieInformation(String title) throws MovieInfoNotFoundException {
        return null;
    }
}
