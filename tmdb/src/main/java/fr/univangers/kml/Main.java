package fr.univangers.kml;

import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

public class Main {
    public static void main(String[] args) {
        try {
            MovieInformationClient mic = MovieInformationClientFactory.getClient();
            MovieInfoDto movieInfoDto = mic.findMovieInformation("the matrix");

            System.out.println(movieInfoDto.toString());
        } catch (MovieInfoNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
