package fr.univangers.kml;

/**
 * Interface defining operations supported by the Virtual Movie Service client.
 */
public interface ClientVirtualMovieService {

    /**
     * Searches for aggregated movie information by title.
     *
     * @param title The title of the movie to search for
     * @return A JSON string representing the VirtualServiceMovieDto
     * @throws Exception If the movie is not found or an HTTP error occurs
     */
    String findMovieByTitle(String title) throws Exception;
}