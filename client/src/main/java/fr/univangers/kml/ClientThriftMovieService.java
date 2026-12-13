package fr.univangers.kml;

import fr.univangers.kml.dto.ClientMovieDto;

/**
 * Interface defining operations for direct communication with the Thrift Movie Service.
 */
public interface ClientThriftMovieService {

    /**
     * Adds or updates a movie entry in the Thrift service.
     *
     * @param movie The ClientMovieDto containing movie details
     * @throws Exception If a network or RPC error occurs
     */
    void addMovie(ClientMovieDto movie) throws Exception;
}