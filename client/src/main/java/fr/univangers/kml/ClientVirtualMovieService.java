package fr.univangers.kml;

import fr.univangers.kml.dto.ClientMovieDto;

public interface ClientVirtualMovieService {
    String findMovieByTitle(String title) throws Exception;

    void addMovie(ClientMovieDto movie) throws Exception;
}