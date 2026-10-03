package fr.univangers.kml.dto;

public class AddMovieInputDto {
    private String title;
    private short year;
    private String visualisationDate;
    private Double points;


    public AddMovieInputDto(String title, short year, String visualisationDate, Double points) {
        this.title = title;
        this.year = year;
        this.visualisationDate = visualisationDate;
        this.points = points;
    }

    // Getters et Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public short getYear() { return year; }
    public void setYear(short year) { this.year = year; }

    public String getVisualisationDate() { return visualisationDate; }
    public void setVisualisationDate(String visualisationDate) { this.visualisationDate = visualisationDate; }

    public Double getPoints() { return points; }
    public void setPoints(Double points) { this.points = points; }
}
