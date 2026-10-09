package fr.univangers.kml.commands;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.kml.ClientVirtualMovieServiceFactory;

import java.util.ArrayList;
import java.util.List;

public class FindMovieInformationCommand implements ICommand {
    @Override
    public void execute(String prefix, List<String> args) throws IllegalArgumentException {
        if(args.size() != 1) {
            throw new IllegalArgumentException("Correct use is \"" + prefix + " <title>\"");
        }

        String title = args.getFirst();

        try {
            String jsonResult = ClientVirtualMovieServiceFactory.getService().findMovieByTitle(title);
            System.out.println("Résultat trouvé : ");
            System.out.println(jsonResult);
            System.out.println(mapStringOutput(jsonResult));
        } catch (Exception e) {
            System.err.println("Échec de la recherche : " + e.getMessage());
        }
    }

    private String mapStringOutput(String result) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(result);

            StringBuilder sb = new StringBuilder();

            String title = root.path("title").asText("Titre inconnu");
            int year = root.path("year").asInt(0);

            sb.append("\n==================================================\n");
            sb.append(title.toUpperCase()).append(" (").append(year).append(")\n");
            sb.append("==================================================\n");

            JsonNode visuDateNode = root.get("visualisationDate");
            if (visuDateNode != null && !visuDateNode.isNull() && !visuDateNode.asText().isEmpty()) {
                sb.append("Visionné le : ").append(visuDateNode.asText()).append("\n");
            } else {
                sb.append("Visionné le : Non visionné\n");
            }

            JsonNode pointsNode = root.get("points");
            if (pointsNode != null && !pointsNode.isNull()) {
                sb.append("Note        : ").append(pointsNode.asText()).append("/10\n");
            } else {
                sb.append("Note        : Non noté\n");
            }

            sb.append("--------------------------------------------------\n");

            JsonNode genresNode = root.path("genres");
            if (genresNode.isArray() && !genresNode.isEmpty()) {
                List<String> genres = new ArrayList<>();
                for (JsonNode genre : genresNode) {
                    genres.add(genre.asText());
                }
                sb.append("Genres      : ").append(String.join(", ", genres)).append("\n");
            } else {
                sb.append("Genres      : (Information TMDB non disponible)\n");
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
                        actorName = "Inconnu";
                    }
                    if (characterName.isBlank()) {
                        characterName = "Inconnu";
                    }

                    sb.append("   - ").append(actorName).append(" (rôle : ").append(characterName).append(")\n");
                }

                if (charactersNode.size() > 5) {
                    sb.append("   ... et ").append(charactersNode.size() - 5).append(" autres acteurs.\n");
                }
            } else {
                sb.append("Casting     : (Information TMDB non disponible)\n");
            }

            sb.append("==================================================\n");

            return sb.toString();

        } catch (Exception e) {
            return "Erreur de formatage. Données brutes : \n" + result;
        }
    }
}
