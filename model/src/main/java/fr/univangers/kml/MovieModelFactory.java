package fr.univangers.kml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.kml.models.MovieModel;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Logger;

public class MovieModelFactory {
    private static final MovieModel movieModel;

    private MovieModelFactory(){
    }

    public static MovieModel getModel() {
        return movieModel;
    }

    static {
        movieModel = new MovieModelImpl();
        fillList("/movies_100.json");
    }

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
                    String title = node.path("title").asText();
                    int yearInt = node.path("year").asInt();
                    short year = (short) yearInt;


                    JsonNode visInfo = node.path("visualisationinfo");
                    String visualisationDateStr = visInfo.path("date").asText();
                    Date visualisationDate = formatter.parse(visualisationDateStr);
                    double ratingDouble = visInfo.path("rating").asDouble();

                    short rating = (short) (ratingDouble*10);

                    movieModel.addMovie(title, year, visualisationDate, rating);
                    System.out.println("AJout de " + title);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'accès au fichier : " + e.getMessage());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Fin de l'ajout");
    }
}
