package fr.univangers.kml;

import fr.univangers.kml.dto.VirtualServiceMovieDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;
import fr.univangers.kml.thrift.MovieDto;
import fr.univangers.kml.thrift.ServiceMovieNotFoundException;

public interface VirtualMovieInformationService {

    // public void addMovie(MovieDto movie);

    VirtualServiceMovieDto findMovie(String title) throws MovieInfoNotFoundException, ServiceMovieNotFoundException;
}
