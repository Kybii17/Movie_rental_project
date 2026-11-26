package fr.univangers.kml.commands;

import fr.univangers.kml.MovieSystemFacade;
import fr.univangers.kml.dto.ClientMovieDto;

import java.util.List;

/**
 * CLI command responsible for parsing arguments and adding a new movie via the system facade.
 */
public class AddMovieCommand implements ICommand {

    /**
     * Executes the add_movie command with either 2 arguments (title, year)
     * or 4 arguments (title, year, visualisation_date, points).
     *
     * @param prefix The command keyword invoked by the user
     * @param args The list of parsed command arguments
     * @throws IllegalArgumentException If arguments are missing, malformed, or out of range
     */
    @Override
    public void execute(String prefix, List<String> args) throws IllegalArgumentException {
        if (args.size() != 4 && args.size() != 2) {
            throw new IllegalArgumentException("Arguments error : Correct use is '" + prefix + " <title> <year> [<visualisation_date> <points>]'");
        }

        String title = args.get(0);

        // Parse release year
        short year;
        try {
            year = Short.parseShort(args.get(1));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Arguments error : <year> must be a number");
        }

        String visualisationDate = null;
        Double points = null;

        // Parse optional viewing date and rating
        if (args.size() == 4) {
            visualisationDate = args.get(2);

            try {
                points = Double.parseDouble(args.get(3));
                if (points < 0 || points > 10) {
                    throw new IllegalArgumentException("Arguments error : <points> must be between 0 and 10");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Arguments error : <points> must be a number");
            }
        }

        // Delegate creation to the facade
        try {
            ClientMovieDto movie = new ClientMovieDto(title, year, visualisationDate, points);
            MovieSystemFacade.getInstance().addMovie(movie);
            System.out.println("The movie '" + title + "' has been added");
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}