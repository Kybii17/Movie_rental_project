package fr.univangers.kml.dto;

import java.net.URL;
import java.util.Arrays;
import java.util.List;

public class MovieInfoDto {
    private String title;
    private List<String> genre;
    private String posterPath;
    private short year;
    private List<CharacterDto> characters;

    public MovieInfoDto(String title, List<String> genre, String posterPath, short year, List<CharacterDto> characters) {
        this.title = title;
        this.genre = genre;
        this.posterPath = posterPath;
        this.year = year;
        this.characters = characters;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getGenre() {
        return genre;
    }

    public void setGenre(List<String> genre) {
        this.genre = genre;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public short getYear() {
        return year;
    }

    public void setYear(short year) {
        this.year = year;
    }

    public List<CharacterDto> getCharacters() {
        return characters;
    }

    public void setCharacters(List<CharacterDto> characters) {
        this.characters = characters;
    }

    @Override
    public String toString() {
        return "MovieInfoDto [\n" +
                "title=" + title + ",\n" +
                "genre=" + genre + ",\n" +
                "posterPath=" + posterPath + ",\n" +
                "year=" + year + ",\n" +
                "characters=" + characters +
                "\n]";
    }
}
