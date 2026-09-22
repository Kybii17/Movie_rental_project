package fr.univangers.kml.models;

import java.util.Date;

public class VisualisationInfo {

    private Date visualisationDate;
    private int punctuation;

    public VisualisationInfo(Date visualisationDate, int punctuation){
        this.visualisationDate = visualisationDate;
        this.punctuation = punctuation;
    }

    public Date getVisualisationDate() {
        return visualisationDate;
    }

    public void setVisualisationDate(Date visualisationDate) {
        this.visualisationDate = visualisationDate;
    }

    public int getPunctuation() {
        return punctuation;
    }

    public void setPunctuation(int punctuation) {
        this.punctuation = punctuation;
    }
}
