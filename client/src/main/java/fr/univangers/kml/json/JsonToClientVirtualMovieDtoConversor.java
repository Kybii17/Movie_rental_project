package fr.univangers.kml.json;

import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fr.univangers.kml.dto.ClientMovieDto;

public class JsonToClientVirtualMovieDtoConversor {

    public static ObjectNode toObjectNode(ClientMovieDto movie) {
        ObjectNode movieObject = JsonNodeFactory.instance.objectNode();

        movieObject.put("title", movie.getTitle());
        movieObject.put("year", movie.getYear());

        if (movie.getVisualisationDate() != null) {
            movieObject.put("visualisationDate", movie.getVisualisationDate());
        } else {
            movieObject.putNull("visualisationDate");
        }

        if (movie.getPoints() != null) {
            movieObject.put("points", movie.getPoints());
        } else {
            movieObject.putNull("points");
        }

        return movieObject;
    }
}