package fr.univangers.kml.dto;

import java.net.URL;

/**
 * DTO representing a movie character and the biographical details
 * of the actor.
 */
public class CharacterDto {
    private String characterName;
    private URL imgurl;
    private String actorName;
    private String birthday;
    private String deathday;
    private String placeOfBirth;

    /**
     * Constructs a new CharacterDto.
     *
     * @param characterName the name of the character in the movie
     * @param imgurl        the URL to the actor's profile picture
     * @param actorName     the name of the actor
     * @param birthday      the actor's date of birth
     * @param deathday      the actor's date of death, if applicable
     * @param placeOfBirth  the actor's place of birth
     */
    public CharacterDto(String characterName, URL imgurl, String actorName, String birthday, String deathday, String placeOfBirth) {
        this.characterName = characterName;
        this.imgurl = imgurl;
        this.actorName = actorName;
        this.birthday = birthday;
        this.deathday = deathday;
        this.placeOfBirth = placeOfBirth;
    }

    /**
     * Returns the name of the character.
     *
     * @return the character name
     */
    public String getCharacterName() {
        return characterName;
    }

    /**
     * Sets the name of the character.
     *
     * @param characterName the new character name
     */
    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    /**
     * Returns the URL of the actor's profile image.
     *
     * @return the image URL, or null if unavailable
     */
    public URL getImgurl() {
        return imgurl;
    }

    /**
     * Sets the URL of the actor's profile image.
     *
     * @param imgurl the new image URL
     */
    public void setImgurl(URL imgurl) {
        this.imgurl = imgurl;
    }

    /**
     * Returns the name of the actor.
     *
     * @return the actor name
     */
    public String getActorName() {
        return actorName;
    }

    /**
     * Sets the name of the actor.
     *
     * @param actorName the new actor name
     */
    public void setActorName(String actorName) {
        this.actorName = actorName;
    }

    /**
     * Returns the actor's birthday.
     *
     * @return the birthday string
     */
    public String getBirthday() {
        return birthday;
    }

    /**
     * Sets the actor's birthday.
     *
     * @param birthday the new birthday string
     */
    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    /**
     * Returns the actor's date of death.
     *
     * @return the deathday string, or null / "null" if the actor is alive
     */
    public String getDeathday() {
        return deathday;
    }

    /**
     * Sets the actor's date of death.
     *
     * @param deathday the new deathday string
     */
    public void setDeathday(String deathday) {
        this.deathday = deathday;
    }

    /**
     * Returns the actor's place of birth.
     *
     * @return the place of birth
     */
    public String getPlaceOfBirth() {
        return placeOfBirth;
    }

    /**
     * Sets the actor's place of birth.
     *
     * @param placeOfBirth the new place of birth
     */
    public void setPlaceOfBirth(String placeOfBirth) {
        this.placeOfBirth = placeOfBirth;
    }

    /**
     * Returns a string representation of this CharacterDto.
     *
     * @return a string describing the character and actor
     */
    @Override
    public String toString() {
        return "CharacterDto [\n" +
                "characterName=" + characterName + ",\n" +
                "imgurl=" + imgurl + ",\n" +
                "actorName=" + actorName + ",\n" +
                "birthday=" + birthday + ",\n" +
                "deathday=" + deathday + ",\n" +
                "placeOfBirth=" + placeOfBirth +
                "\n]";
    }
}