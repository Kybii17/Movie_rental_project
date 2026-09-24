package fr.univangers.kml;

import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

public interface MovieInformationClient {
    MovieInfoDto findMovieInformation(String title) throws MovieInfoNotFoundException;
}
