package fr.univangers.kml.thrift.service;

import fr.univangers.kml.MovieModelFactory;
import fr.univangers.kml.exceptions.MovieAlreadyExists;
import fr.univangers.kml.exceptions.MovieNotFoundException;
import fr.univangers.kml.models.Movie;
import fr.univangers.kml.models.MovieModel;

import fr.univangers.kml.thrift.generated.MovieDto;
import fr.univangers.kml.thrift.generated.MovieService;
import fr.univangers.kml.thrift.generated.ServiceMovieNotFoundException;
import fr.univangers.kml.thrift.mapper.MovieMapper;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.thrift.TException;

/**
 * Implementation of the generated Thrift MovieService interface.
 * This class acts as an adapter, translating Thrift DTOs
 * into internal domain models and vice versa
 */
public class MovieServiceThriftImpl implements MovieService.Iface {
    private final MovieModel movieModel;

    /**
     * Initializes the Thrift service with the internal domain model instance
     */
    public MovieServiceThriftImpl() {
        this.movieModel = MovieModelFactory.getModel();
    }

    /**
     * Adds a new movie or a new visualization to an existing movie
     * 
     * @param movieDto The Thrift DTO containing movie details
     * @throws TException If the date format is invalid or id a domain exception occurs
     */
    @Override
    public void addMovie(MovieDto movieDto) throws TException {
        try {
            Date visuDate = MovieMapper.parseDate(movieDto.getVisualisationDate());
            // Give business logic to the domain model
            movieModel.addMovie(movieDto.getTitle(), movieDto.getYear(), visuDate, movieDto.getPoints());
        } catch (ParseException e) {
            throw new TException("Invalid date format: " + movieDto.getVisualisationDate(), e);
        } catch (MovieAlreadyExists e) {
            throw new TException(e.getMessage());
        }
    }

    /**
     * Retrieves a movie by its title
     * 
     * @param title The title of the movie to search for
     * @return A mapped MovieDto containg the movie details
     * @throws ServiceMovieNotFoundException If the movie doesn't exist in the "database" (our in-memory list)
     */
    @Override
    public MovieDto findMovieByTitle(String title) throws ServiceMovieNotFoundException {
        try {
            Movie movie = movieModel.findMovieByTitle(title);
            return MovieMapper.toDto(movie);
        } catch (MovieNotFoundException e) {
            // Translate domain exception to Thrift exception
            throw new ServiceMovieNotFoundException("Movie not found: " + title);
        }
    }

    /**
     * Retrieves a list of all movies released in a specific year
     * 
     * @param year The release year to filter by
     * @return A list of mapped MovieDto objects (empty if none are found)
     */
    @Override
    public List<MovieDto> findMovieByYear(short year) {
        List<Movie> movies = movieModel.findMovieByYear(year);

        // Convert the list of domain Movies into a list of Thrift DTOs
        return movies.stream()
            .map(MovieMapper::toDto)
            .collect(Collectors.toList());
    }
}
