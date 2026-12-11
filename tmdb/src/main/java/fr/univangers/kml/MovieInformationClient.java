package fr.univangers.kml;

import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

/**
 * Client interface for retrieving movie information from an external data source.
 */
public interface MovieInformationClient {
    /**
     * Searches for and retrieves detailed information about a movie by its title.
     *
     * @param title the title of the movie to search for
     * @return a MovieInfoDto containing the movie's details
     * @throws MovieInfoNotFoundException if the movie cannot be found or the title is invalid
     */
    MovieInfoDto findMovieInformation(String title) throws MovieInfoNotFoundException;
}
