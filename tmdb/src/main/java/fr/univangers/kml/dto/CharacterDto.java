package fr.univangers.kml.dto;

public class CharacterDto {
    private String characterName;
    private String imgurl;
    private String actorName;
    private String birthday;
    private String deathday;
    private String placeOfBirth;


    public CharacterDto(String characterName, String imgurl, String actorName, String birthday, String deathday, String placeOfBirth) {
        this.characterName = characterName;
        this.imgurl = imgurl;
        this.actorName = actorName;
        this.birthday = birthday;
        this.deathday = deathday;
        this.placeOfBirth = placeOfBirth;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public String getImgurl() {
        return imgurl;
    }

    public void setImgurl(String imgurl) {
        this.imgurl = imgurl;
    }

    public String getActorName() {
        return actorName;
    }

    public void setActorName(String actorName) {
        this.actorName = actorName;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getDeathday() {
        return deathday;
    }

    public void setDeathday(String deathday) {
        this.deathday = deathday;
    }

    public String getPlaceOfBirth() {
        return placeOfBirth;
    }

    public void setPlaceOfBirth(String placeOfBirth) {
        this.placeOfBirth = placeOfBirth;
    }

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
