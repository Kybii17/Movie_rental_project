package fr.univangers.kml.thrift.mapper;

import fr.univangers.kml.models.Movie;
import fr.univangers.kml.models.VisualisationInfo;

import fr.univangers.kml.thrift.generated.MovieDto;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class to handle data conversion between internal Movie model and Thrift DTOs
 */
public class MovieMapper {
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    /**
     * Private constructor to prevent instantiation of this utility class
     */
    private MovieMapper() {}

    /**
     * Converts a domain Movie object into a Thrift MovieDto
     *
     * @param movie The domain Movie object to convert
     * @return A mapped MovieDto, or null if the input is null
     */
    public static MovieDto toDto(Movie movie) {
        if (movie == null) return null;

        MovieDto dto = new MovieDto();
        dto.setTitle(movie.getTitle());
        dto.setYear(movie.getYear());

        if (movie.getVisuInfo() != null) {
            // Keeping the most recent visualization
            VisualisationInfo latestVisualisation = movie.getVisuInfo(); // or getLast() depending on where we'll add the new information

            // Convert Date to String
            SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
            dto.setVisualisationDate(formatter.format(latestVisualisation.getVisualisationDate()));
            dto.setPoints(latestVisualisation.getPunctuation());
        }

        return dto;
    }

    /**
     * Converts a Thrift MovieDto into a Movie object
     *
     * @param dto The Thrift MovieDto to convert
     * @return A mapped Movie object, or null if the input is null
     */
    public static Movie toMovie(MovieDto dto) {
        if (dto == null) return null;

        Movie movie = new Movie(dto.getTitle(), dto.getYear());

        // Process visualization info only if the date string if provided
        if (dto.getVisualisationDate() != null && !dto.getVisualisationDate().isEmpty()) {
            try {
                Date date = parseDate(dto.getVisualisationDate());
                VisualisationInfo info = new VisualisationInfo(date, dto.getPoints());

                movie.setVisuInfo(info);
            } catch (ParseException e) {
                System.err.println("Invalid date format: " + dto.getVisualisationDate());
            }
        }

        return movie;
    }

    /**
     * Parses a string date into a Java Date object
     *
     * @param dateStr The date string to parse
     * @return A Date object, or null if the string is empty or null
     * @throws ParseException If the string doesn't match the expected format (yyyy-MM-dd)
     */
    public static Date parseDate(String dateStr) throws ParseException {
        if (dateStr == null || dateStr.isEmpty()) return null;

        SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
        return formatter.parse(dateStr);
    }
}
