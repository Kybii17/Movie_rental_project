package fr.univangers.kml;

import fr.univangers.kml.thrift.generated.MovieDto;
import fr.univangers.kml.thrift.generated.ServiceMovieNotFoundException;

import fr.univangers.kml.dto.VirtualServiceMovieDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

/**
 * Interface defining the contract for the virtual movie aggregation service.
 */
public interface VirtualMovieInformationService {

    /**
     * Retrieves combined movie information from both the internal Thrift service
     * and the external TMDb API.
     *
     * @param title The title of the movie to search for
     * @return A VirtualServiceMovieDto containing aggregated movie details
     * @throws MovieInfoNotFoundException If movie metadata cannot be found on TMDb
     * @throws ServiceMovieNotFoundException If the movie does not exist in the Thrift database
     */
    VirtualServiceMovieDto findMovie(String title) throws MovieInfoNotFoundException, ServiceMovieNotFoundException;
}
