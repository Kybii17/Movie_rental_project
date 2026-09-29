package fr.univangers.kml.models;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private String title;
    private short year;
    private List<VisualisationInfo> visuList;

    public Movie(String title, short year){
        this.title = title;
        this.year = year;
        this.visuList = new ArrayList<>();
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

    public List<VisualisationInfo> getVisuList() {
        return visuList;
    }

    public void setVisuList(List<VisualisationInfo> visuList) {
        this.visuList = visuList;
    }
}
