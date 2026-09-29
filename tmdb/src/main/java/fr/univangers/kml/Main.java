package fr.univangers.kml;

import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

public class Main {
    public static void main(String[] args) {
        try {
            MovieInformationClient mic = MovieInformationClientFactory.getClient();

            MovieInfoDto movieExist = mic.findMovieInformation("the matrix");
            System.out.println(movieExist.toString());

            /*MovieInfoDto movieNotExist = mic.findMovieInformation("un film qui n existe pas");
            System.out.println(movieNotExist.toString());

            MovieInfoDto movieNull = mic.findMovieInformation(null);
            System.out.println(movieNull.toString());*/
        } catch (MovieInfoNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
