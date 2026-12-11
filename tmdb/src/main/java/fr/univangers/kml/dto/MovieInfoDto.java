package fr.univangers.kml.dto;

import java.net.URL;
import java.util.Arrays;
import java.util.List;

/**
 * DTO representing the main information of a movie.
 */
public class MovieInfoDto {
    private String title;
    private List<String> genres;
    private URL posterPath;
    private short year;
    private List<CharacterDto> characters;

    /**
     * Constructs a new MovieInfoDto.
     *
     * @param title      the title of the movie
     * @param genres     the list of genres associated with the movie
     * @param posterPath the URL to the movie's poster image
     * @param year       the release year of the movie
     * @param characters the list of characters and cast members in the movie
     */
    public MovieInfoDto(String title, List<String> genres, URL posterPath, short year, List<CharacterDto> characters) {
        this.title = title;
        this.genres = genres;
        this.posterPath = posterPath;
        this.year = year;
        this.characters = characters;
    }

    /**
     * Returns the title of the movie.
     *
     * @return the movie title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the movie.
     *
     * @param title the new movie title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the list of genres of the movie.
     *
     * @return the list of genres
     */
    public List<String> getGenre() {
        return genres;
    }

    /**
     * Sets the list of genres of the movie.
     *
     * @param genres the new list of genres
     */
    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    /**
     * Returns the URL of the movie's poster.
     *
     * @return the poster URL, or null if unavailable
     */
    public URL getPosterPath() {
        return posterPath;
    }

    /**
     * Sets the URL of the movie's poster.
     *
     * @param posterPath the new poster URL
     */
    public void setPosterPath(URL posterPath) {
        this.posterPath = posterPath;
    }

    /**
     * Returns the release year of the movie.
     *
     * @return the release year
     */
    public short getYear() {
        return year;
    }

    /**
     * Sets the release year of the movie.
     *
     * @param year the new release year
     */
    public void setYear(short year) {
        this.year = year;
    }

    /**
     * Returns the list of characters in the movie.
     *
     * @return the list of CharacterDto objects
     */
    public List<CharacterDto> getCharacters() {
        return characters;
    }

    /**
     * Sets the list of characters in the movie.
     *
     * @param characters the new list of CharacterDto objects
     */
    public void setCharacters(List<CharacterDto> characters) {
        this.characters = characters;
    }

    /**
     * Returns a string representation of this MovieInfoDto.
     *
     * @return a string describing the movie
     */
    @Override
    public String toString() {
        return "MovieInfoDto [\n" +
                "title=" + title + ",\n" +
                "genres=" + genres + ",\n" +
                "posterPath=" + posterPath + ",\n" +
                "year=" + year + ",\n" +
                "characters=" + characters +
                "\n]";
    }
}
