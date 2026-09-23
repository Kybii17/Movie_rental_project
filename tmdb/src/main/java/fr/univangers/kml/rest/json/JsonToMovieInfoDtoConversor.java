package fr.univangers.kml.rest.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fr.univangers.kml.dto.CharacterDto;
import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.utils.exceptions.ObjectMapperFactory;
import fr.univangers.kml.utils.exceptions.ParsingException;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static fr.univangers.kml.rest.json.JsonToCharacterDtoConversor.toCharacterDto;

public class JsonToMovieInfoDtoConversor {
    public static MovieInfoDto toMovieInfoDto(InputStream jsonCharacter) throws ParsingException {
        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonCharacter);
            if (rootNode.getNodeType() != JsonNodeType.OBJECT) {
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                return toMovieInfoDto(rootNode);
            }
        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    public static List<MovieInfoDto> toMovieInfoDtos(InputStream jsonMovieInfos) throws ParsingException {
        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonMovieInfos);
            if (rootNode.getNodeType() != JsonNodeType.ARRAY) {
                throw new ParsingException("Unrecognized JSON (array expected)");
            } else {
                ArrayNode movieInfosArray = (ArrayNode) rootNode;
                List<MovieInfoDto> movieInfosDtos = new ArrayList<>(movieInfosArray.size());
                for (JsonNode movieInfosNode : movieInfosArray) {
                    movieInfosDtos.add(toMovieInfoDto(movieInfosNode));
                }
                return movieInfosDtos;
            }
        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    private static MovieInfoDto toMovieInfoDto(JsonNode movieInfoNode) throws ParsingException {
        if (movieInfoNode.getNodeType() != JsonNodeType.OBJECT) {
            throw new ParsingException("Unrecognized JSON (object expected)");
        } else {
            ObjectNode movieInfoObject = (ObjectNode) movieInfoNode;

            String title = getSafeString(movieInfoObject, "title");
            String posterPath = getSafeString(movieInfoObject, "poster_path");

            short year = 0;
            JsonNode yearNode = movieInfoObject.get("year");
            if (!yearNode.isMissingNode() && !yearNode.isNull()) {
                year = (short) yearNode.asInt();
            }

            List<String> genres = new ArrayList<>();
            JsonNode genresArray = movieInfoObject.get("genres");
            if (genresArray.isArray()) {
                for (JsonNode genreNode : genresArray) {
                    genres.add(genreNode.asText());
                }
            }

            List<CharacterDto> characters = new ArrayList<>();
            JsonNode charactersArray = movieInfoObject.path("characters");
            if (charactersArray.isArray()) {
                for (JsonNode charNode : charactersArray) {
                    characters.add(toCharacterDto(charNode));
                }
            }

            return new MovieInfoDto(title, genres, posterPath, year, characters);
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
