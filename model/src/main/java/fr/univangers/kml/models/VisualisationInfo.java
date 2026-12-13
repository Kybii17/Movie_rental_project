package fr.univangers.kml.models;

import java.util.Date;

/**
 * Stores information about a movie's visualization
 * including the date and the assigned rating
 */
public class VisualisationInfo {
    private Date visualisationDate;
    private short punctuation;

    public VisualisationInfo(Date visualisationDate, short punctuation){
        this.visualisationDate = visualisationDate;
        this.punctuation = punctuation;
    }

    public Date getVisualisationDate() {
        return visualisationDate;
    }

    public void setVisualisationDate(Date visualisationDate) {
        this.visualisationDate = visualisationDate;
    }

    public short getPunctuation() {
        return punctuation;
    }

    public void setPunctuation(short punctuation) {
        this.punctuation = punctuation;
    }
}
