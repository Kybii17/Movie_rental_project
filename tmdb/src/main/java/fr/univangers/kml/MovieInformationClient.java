package fr.univangers.kml;

import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

public interface MovieInformationClient {
    public MovieInfoDto findMovieInformation(String title) throws MovieInfoNotFoundException;
}
