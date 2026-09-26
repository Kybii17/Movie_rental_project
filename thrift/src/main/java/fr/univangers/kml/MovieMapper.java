package fr.univangers.kml;

import fr.univangers.kml.thrift.MovieDto;
import fr.univangers.kml.models.Movie;
import fr.univangers.kml.models.VisualisationInfo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MovieMapper {
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    /**
     * Converts a Movie object into a Thrift MovieDto
     *
     * @param movie The Movie object to convert
     * @return A mapped MovieDto, or null if the input is null
     */
    public static MovieDto toDto(Movie movie) {
        if (movie == null) return null;

        MovieDto dto = new MovieDto();
        dto.setTitle(movie.getTitle());
        dto.setYear(movie.getYear());

        if (movie.getVisuList() != null && !movie.getVisuList().isEmpty()) {
            // Keeping the most recent visualization
            VisualisationInfo latestVisualisation = movie.getVisuList().getFirst(); // or getLast() depending on where we'll add the new information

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

        if (dto.getVisualisationDate() != null && !dto.getVisualisationDate().isEmpty()) {
            try {
                Date date = parseDate(dto.getVisualisationDate());
                VisualisationInfo info = new VisualisationInfo(date, dto.getPoints());

                movie.getVisuList().add(info);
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
     * @throws ParseException If th string doesn't match the expected format
     */
    public static Date parseDate(String dateStr) throws ParseException {
        if (dateStr == null || dateStr.isEmpty()) return null;

        SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
        return formatter.parse(dateStr);
    }
}
