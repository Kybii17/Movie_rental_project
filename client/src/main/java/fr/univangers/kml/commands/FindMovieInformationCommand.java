package fr.univangers.kml.commands;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.kml.ClientVirtualMovieServiceFactory;

import java.lang.instrument.IllegalClassFormatException;
import java.util.ArrayList;
import java.util.IllegalFormatException;
import java.util.List;

public class FindMovieInformationCommand implements ICommand {
    @Override
    public void execute(String prefix, List<String> args) throws IllegalArgumentException {
        if(args.size() != 1) {
            throw new IllegalArgumentException("Arguments error : Correct use is '" + prefix + " <title>'");
        }

        String title = args.getFirst();

        try {
            String jsonResult = ClientVirtualMovieServiceFactory.getService().findMovieByTitle(title);
            System.out.println(mapStringOutput(jsonResult));
        } catch (Exception e) {
            throw new IllegalArgumentException("Movie '" + args.getFirst() + "' not found");
        }
    }

    private String mapStringOutput(String result) throws IllegalFormatException {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(result);

            StringBuilder sb = new StringBuilder();

            String title = root.path("title").asText("Unknown title");
            int year = root.path("year").asInt(0);

            sb.append("\n==================================================\n");
            sb.append(title.toUpperCase()).append(" (").append(year).append(")\n");
            sb.append("==================================================\n");

            JsonNode visuDateNode = root.get("visualisationDate");
            if (visuDateNode != null && !visuDateNode.isNull() && !visuDateNode.asText().isEmpty()) {
                sb.append("Viewed on\t: ").append(visuDateNode.asText()).append("\n");
            } else {
                sb.append("Viewed on\t: Not viewed\n");
            }

            JsonNode pointsNode = root.get("points");
            if (pointsNode != null && !pointsNode.isNull()) {
                sb.append("Rating\t\t: ").append(pointsNode.asText()).append("/10\n");
            } else {
                sb.append("Rating\t\t: Not rated\n");
            }

            sb.append("--------------------------------------------------\n");

            JsonNode genresNode = root.path("genres");
            if (genresNode.isArray() && !genresNode.isEmpty()) {
                List<String> genres = new ArrayList<>();
                for (JsonNode genre : genresNode) {
                    genres.add(genre.asText());
                }
                sb.append("Genres\t\t: ").append(String.join(", ", genres)).append("\n");
            } else {
                sb.append("Genres\t\t: (Information TMDB not available)\n");
            }

            JsonNode charactersNode = root.path("characters");
            if (charactersNode.isArray() && !charactersNode.isEmpty()) {
                sb.append("Casting     :\n");

                int maxActors = Math.min(5, charactersNode.size());
                for (int i = 0; i < maxActors; i++) {
                    JsonNode charNode = charactersNode.get(i);
                    String actorName = charNode.path("actorName").asText("");
                    String characterName = charNode.path("characterName").asText("");

                    if (actorName.isBlank()) {
                        actorName = "Unknown";
                    }
                    if (characterName.isBlank()) {
                        characterName = "Unknown";
                    }

                    sb.append("   - ").append(actorName).append(" (rôle : ").append(characterName).append(")\n");
                }

                if (charactersNode.size() > 5) {
                    sb.append("   ... and ").append(charactersNode.size() - 5).append(" other actors.\n");
                }
            } else {
                sb.append("Casting     : (Information TMDB not available)\n");
            }

            sb.append("==================================================");

            return sb.toString();

        } catch (Exception e) {
            throw new IllegalArgumentException("Formating error, data : \n" + result);
        }
    }
}
