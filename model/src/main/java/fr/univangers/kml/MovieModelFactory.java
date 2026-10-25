package fr.univangers.kml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.kml.models.MovieModel;

import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Factory class for creating and provding a singleton instance of the MovieModel,
 * initialized with data from a JSON file
 */
public class MovieModelFactory {
    private static final MovieModel movieModel;

    /**
     * Private constructor to prevent instantiation
     */
    private MovieModelFactory() {}

    /**
     * Returns the singleton instance of the MovieModel
     * 
     * @return The MovieModel instance initialized with movie data
     */
    public static MovieModel getModel() {
        return movieModel;
    }

    // Static block to initialize the movie model and load default data when the class is loaded
    static {
        movieModel = new MovieModelImpl();
        fillList("/movies_100.json");
    }


    /**
     * Parses a JSON file to populate the movie model with initial data
     * 
     * @param path The path to the JSON file
     */
    private static void fillList(String path){
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream is = MovieModelFactory.class.getResourceAsStream(path)) {
            if (is == null) {
                System.err.println("Fichier " + path + " introuvable");
                return;
            }

            JsonNode rootNode = mapper.readTree(is);

            if (rootNode.isArray()) {
                for (JsonNode node : rootNode) {
                    // Extract basic information
                    String title = node.path("title").asText();
                    int yearInt = node.path("year").asInt();
                    short year = (short) yearInt;

                    // Extract and parse visualization info
                    JsonNode visInfo = node.path("visualisationinfo");
                    String visualisationDateStr = visInfo.path("date").asText();
                    Date visualisationDate = formatter.parse(visualisationDateStr);
                    
                    // Convert rating from double to short (e.g., 8.5 becomes 85)
                    double ratingDouble = visInfo.path("rating").asDouble();
                    short rating = (short) (ratingDouble*10);

                    movieModel.addMovie(title, year, visualisationDate, rating);
                }
            }
        } catch (IOException e) {
            System.err.println("Error accesing the file: " + e.getMessage());
        } catch (ParseException e) {
            throw new RuntimeException("Error parsing visualization date", e);
        }
    }
}
