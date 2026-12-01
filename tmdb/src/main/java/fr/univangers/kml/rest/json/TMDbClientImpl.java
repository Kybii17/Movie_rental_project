package fr.univangers.kml.rest.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.kml.MovieInformationClient;
import fr.univangers.kml.dto.CharacterDto;
import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;
import fr.univangers.kml.utils.exceptions.ObjectMapperFactory;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Implementation of MovieInformationClient using TMDb REST API.
 * Fetches movie metadata, genres, and cast biographical details in JSON format.
 */
public class TMDbClientImpl implements MovieInformationClient {
    private final String apiKey;
    private static final String BASE_URL = "https://api.themoviedb.org/3/";

    private final HttpClient httpClient;
    private final ObjectMapper mapper;

    /**
     * Initializes the TMDb client, HTTP client, and JSON mapper, and loads the API key
     * from the .env file.
     *
     * @throws IllegalStateException if the {@code TMDB_API_KEY} environment variable is missing or empty
     */
    public TMDbClientImpl() {
        httpClient = HttpClient.newHttpClient();
        mapper = ObjectMapperFactory.instance();

        Dotenv dotenv = Dotenv.configure().directory("./").load();
        apiKey = dotenv.get("TMDB_API_KEY");

        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("API key not found");
        }
    }

    /**
     * Searches TMDb for a movie by its title and aggregates its general details,
     * genres, and full cast information with biographical data.
     *
     * @param title the title of the movie to search for
     * @return a populated MovieInfoDto corresponding to the first matching result
     * @throws MovieInfoNotFoundException if the title is null, empty, not found, or if a URL is malformed
     */
    @Override
    public MovieInfoDto findMovieInformation(String title) throws MovieInfoNotFoundException {
        if(title == null) throw new MovieInfoNotFoundException();

        String correctTitle = title.replaceAll("\\s", "%20");
        if(correctTitle.isEmpty()) throw new MovieInfoNotFoundException();

        MovieInfoDto movieInfoDto;

        // RETRIEVE MOVIE
        JsonNode searchMovieNode = get(BASE_URL + "search/movie?query=" + correctTitle + "&include_adult=false&language=en-US&page=1", false);
        int totalResults = searchMovieNode.path("total_results").asInt();

        if(totalResults > 0) {
            JsonNode resultsArrayNode = searchMovieNode.path("results");
            JsonNode firstMovieNode = resultsArrayNode.get(0);

            int movieId = firstMovieNode.path("id").asInt();
            String movieTitle = firstMovieNode.path("title").asText();
            String moviePosterPath = firstMovieNode.path("poster_path").asText();

            String releaseDate = firstMovieNode.path("release_date").asText(null);
            short movieYear = 0;
            if (releaseDate != null && releaseDate.length() >= 4) {
                movieYear = (short) LocalDate.parse(releaseDate).getYear();
            }

            try {
                URL posterUrl = null;
                if (moviePosterPath != null && !moviePosterPath.equals("null") && !moviePosterPath.isEmpty()) {
                    posterUrl = new URL("https://image.tmdb.org/t/p/w500" + moviePosterPath);
                }
                movieInfoDto = new MovieInfoDto(movieTitle, null, posterUrl, movieYear, null);
            } catch (Exception e) {
                throw new MovieInfoNotFoundException(title);
            }

            // RETRIEVE GENRES
            JsonNode genresNode = get("https://api.themoviedb.org/3/genre/movie/list?language=en", false);
            JsonNode genresArrayNode = genresNode.path("genres");

            HashMap<Integer, String> genreMap = new HashMap<>();
            if (genresArrayNode != null && genresArrayNode.isArray()) {
                for (JsonNode genre : genresArrayNode) {
                    genreMap.put(genre.path("id").asInt(), genre.path("name").asText());
                }
            }

            JsonNode genreIdsNode = firstMovieNode.path("genre_ids");
            ArrayList<String> movieGenres = new ArrayList<>();

            if (genreIdsNode != null && genreIdsNode.isArray()) {
                for (JsonNode idNode : genreIdsNode) {
                    int genreId = idNode.asInt();
                    if (genreMap.containsKey(genreId)) {
                        movieGenres.add(genreMap.get(genreId));
                    }
                }
            }

            movieInfoDto.setGenres(movieGenres);

            // RETRIEVE CREDIT
            JsonNode creditsNode = get("https://api.themoviedb.org/3/movie/" + movieId + "/credits?language=en-US", false);
            JsonNode castArrayNode = creditsNode.path("cast");

            ArrayList<CharacterDto> characters = new ArrayList<>();

            JsonNode character;
            for(int i = 0; (character = castArrayNode.get(i)) != null; i++) {
                int personId = character.path("id").asInt();

                // RETRIEVE
                JsonNode personDetailsNode = get("https://api.themoviedb.org/3/person/" + personId + "?language=en-US", false);

                String characterName = character.path("character").asText();
                String imgurl = personDetailsNode.path("profile_path").asText();
                String actorName = character.path("name").asText();
                String birthday = personDetailsNode.path("birthday").asText();
                String deathday = personDetailsNode.path("deathday").asText();
                String placeOfBirth = personDetailsNode.path("place_of_birth").asText();

                try {
                    URL profileUrl = null;
                    if (!imgurl.equals("null") && !imgurl.isEmpty()) {
                        profileUrl = new URL("https://image.tmdb.org/t/p/w500" + imgurl);
                    }
                    characters.add(new CharacterDto(characterName, profileUrl, actorName, birthday, deathday, placeOfBirth));
                } catch (Exception e) {
                    throw new MovieInfoNotFoundException(title);
                }
            }

            movieInfoDto.setCharacters(characters);
        } else {
            throw new MovieInfoNotFoundException(title);
        }

        return movieInfoDto;
    }

    /**
     * Executes an authenticated HTTP GET request to the TMDb API and parses the JSON response.
     *
     * @param uri  the full URI to query
     * @param logs if true, prints the raw JSON response body to standard output
     * @return the root JsonNode of the response
     * @throws RuntimeException if an I/O error occurs or the HTTP request is interrupted
     */
    private JsonNode get(String uri, boolean logs) {
         JsonNode jsonNode;

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .header("accept", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .method("GET", HttpRequest.BodyPublishers.noBody())
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            jsonNode = mapper.readTree(response.body());
            if(logs) System.out.println(response.body());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return jsonNode;
    }
}
