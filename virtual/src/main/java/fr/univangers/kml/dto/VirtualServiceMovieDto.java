package fr.univangers.kml.dto;

import java.net.URL;
import java.util.Date;
import java.util.List;

public class VirtualServiceMovieDto {

    // MovieDto informations
    private String title;
    private short year;
    private String visualisationDate;
    private Double points;

    // MovieInfoDto informations
    // TODO Intégrer year pour affiner recherche film

    private List<String> genres;
    private URL posterPath;
    private List<CharacterDto> characters;
    // TODO est-ce qu'il faut garder le CharacterDto ?


    public VirtualServiceMovieDto(String title, short year, String visualisationDate, Double points, List<String> genres, URL posterPath, List<CharacterDto> characters){
        this.title = title;
        this.year = year;
        this.visualisationDate = visualisationDate;
        this.points = points;

        this.genres = genres;
        this.posterPath = posterPath;
        this.characters = characters;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public short getYear() {
        return year;
    }

    public void setYear(short year) {
        this.year = year;
    }

    public String getVisualisationDate() {
        return visualisationDate;
    }

    public void setVisualisationDate(String visualisationDate) {
        this.visualisationDate = visualisationDate;
    }

    public Double getPoints() {
        return points;
    }

    public void setPoints(Double points) {
        this.points = points;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public URL getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(URL posterPath) {
        this.posterPath = posterPath;
    }

    public List<CharacterDto> getCharacters() {
        return characters;
    }

    public void setCharacters(List<CharacterDto> characters) {
        this.characters = characters;
    }
}
