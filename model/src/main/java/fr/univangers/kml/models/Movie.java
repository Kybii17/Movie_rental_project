package fr.univangers.kml.models;

/**
 * Represents a movie entity containing its core details and visualization information
 */
public class Movie {
    private String title;
    private short year;
    private VisualisationInfo visuInfo;

    public Movie(String title, short year){
        this.title = title;
        this.year = year;
    }

    public Movie(String title, short year, VisualisationInfo visualisationInfo){
        this.title = title;
        this.year = year;
        this.visuInfo = visualisationInfo;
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

    public VisualisationInfo getVisuInfo() {
        return visuInfo;
    }
    public void setVisuInfo(VisualisationInfo visuInfo) {
        this.visuInfo = visuInfo;
    }
}
