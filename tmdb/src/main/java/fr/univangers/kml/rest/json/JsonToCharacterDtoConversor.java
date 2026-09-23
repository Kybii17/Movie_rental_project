package fr.univangers.kml.rest.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fr.univangers.kml.dto.CharacterDto;
import fr.univangers.kml.utils.exceptions.ObjectMapperFactory;
import fr.univangers.kml.utils.exceptions.ParsingException;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class JsonToCharacterDtoConversor {
    public static ObjectNode toObjectNode(CharacterDto character) {
        ObjectNode characterObject = JsonNodeFactory.instance.objectNode();

        characterObject.put("character_name", character.getCharacterName())
                .put("img_url", character.getImgurl())
                .put("actor_name", character.getActorName())
                .put("birthday", character.getBirthday())
                .put("deathday", character.getDeathday())
                .put("place_of_birth", character.getPlaceOfBirth());

        return characterObject;
    }

    public static CharacterDto toCharacterDto(InputStream jsonCharacter) throws ParsingException {
        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonCharacter);
            if (rootNode.getNodeType() != JsonNodeType.OBJECT) {
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                return toCharacterDto(rootNode);
            }
        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    public static List<CharacterDto> toCharacterDtos(InputStream jsonCharacters) throws ParsingException {
        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonCharacters);
            if (rootNode.getNodeType() != JsonNodeType.ARRAY) {
                throw new ParsingException("Unrecognized JSON (array expected)");
            } else {
                ArrayNode charactersArray = (ArrayNode) rootNode;
                List<CharacterDto> characterDtos = new ArrayList<>(charactersArray.size());
                for (JsonNode characterNode : charactersArray) {
                    characterDtos.add(toCharacterDto(characterNode));
                }
                return characterDtos;
            }
        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    static CharacterDto toCharacterDto(JsonNode characterNode) throws ParsingException {
        if (characterNode.getNodeType() != JsonNodeType.OBJECT) {
            throw new ParsingException("Unrecognized JSON (object expected)");
        } else {
            ObjectNode characterObject = (ObjectNode) characterNode;

            String characterName = getSafeString(characterObject, "character_name");
            String imgurl = getSafeString(characterObject, "img_url");
            String actorName = getSafeString(characterObject, "actor_name");
            String birthday = getSafeString(characterObject, "birthday");
            String deathday = getSafeString(characterObject, "deathday");
            String placeOfBirth = getSafeString(characterObject, "place_of_birth");

            return new CharacterDto(characterName, imgurl, actorName, birthday, deathday, placeOfBirth);
        }
    }

    private static String getSafeString(ObjectNode node, String fieldName) {
        JsonNode field = node.get(fieldName);
        if (field.isMissingNode() || field.isNull() || field.asText().equals("null")) {
            return null;
        }
        return field.asText().trim();
    }
}
