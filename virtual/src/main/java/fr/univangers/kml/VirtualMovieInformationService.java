package fr.univangers.kml;

import fr.univangers.kml.thrift.generated.MovieDto;
import fr.univangers.kml.thrift.generated.ServiceMovieNotFoundException;

import fr.univangers.kml.dto.VirtualServiceMovieDto;
import fr.univangers.kml.exceptions.MovieInfoNotFoundException;

public interface VirtualMovieInformationService {

    // public void addMovie(MovieDto movie);

    VirtualServiceMovieDto findMovie(String title) throws MovieInfoNotFoundException, ServiceMovieNotFoundException;
}
