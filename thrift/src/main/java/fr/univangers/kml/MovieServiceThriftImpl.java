package fr.univangers.kml;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import fr.univangers.kml.exceptions.MovieAlreadyExists;
import org.apache.thrift.TException;

import fr.univangers.kml.exceptions.MovieNotFoundException;
import fr.univangers.kml.models.Movie;
import fr.univangers.kml.models.MovieModel;

import fr.univangers.kml.thrift.MovieDto;
import fr.univangers.kml.thrift.MovieService;
import fr.univangers.kml.thrift.ServiceMovieNotFoundException;

public class MovieServiceThriftImpl implements MovieService.Iface {
    private final MovieModel movieModel;

    public MovieServiceThriftImpl() {
        this.movieModel = MovieModelFactory.getModel();
    }

    @Override
    public void addMovie(MovieDto movieDto) throws TException {
        try {
            Date visuDate = MovieMapper.parseDate(movieDto.getVisualisationDate());

            movieModel.addMovie(movieDto.getTitle(), movieDto.getYear(), visuDate, movieDto.getPoints());
        } catch (ParseException e) {
            throw new TException("Invalid date format: " + movieDto.getVisualisationDate(), e);
        } catch (MovieAlreadyExists e) {
            throw new TException(e.getMessage());
        }
    }

    @Override
    public MovieDto findMovieByTitle(String title) throws ServiceMovieNotFoundException {
        try {
            Movie movie = movieModel.findMovieByTitle(title);
            return MovieMapper.toDto(movie);
        } catch (MovieNotFoundException e) {
            throw new ServiceMovieNotFoundException("Movie not found: " + title);
        }
    }

    @Override
    public List<MovieDto> findMovieByYear(short year) {
        List<Movie> movies = movieModel.findMovieByYear(year);

        return movies.stream()
            .map(MovieMapper::toDto)
            .collect(Collectors.toList());
    }
}
