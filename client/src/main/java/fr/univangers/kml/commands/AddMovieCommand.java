package fr.univangers.kml.commands;

import fr.univangers.kml.ClientVirtualMovieServiceFactory;
import fr.univangers.kml.dto.ClientMovieDto;

import java.util.List;

public class AddMovieCommand implements ICommand {
    @Override
    public void execute(String prefix, List<String> args) throws IllegalArgumentException {
        if(args.size() != 4 && args.size() != 2) {
            throw new IllegalArgumentException("Arguments error : Correct use is '" + prefix + " <title> <year> [<visualisation_date> <points>]'");
        }

        String title = args.get(0);

        short year;
        try {
            year = (short) Integer.parseInt(args.get(1));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Arguments error : <year> must be a number");
        }

        String visualisationDate = null;
        Double points = null;

        if (args.size() == 4) {
            visualisationDate = args.get(2);

            try {
                points = Double.parseDouble(args.get(3));
                if(points < 0 || points > 10) throw new IllegalArgumentException("Arguments error : <points> must be between 0 and 10");
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Arguments error : <points> must be a number");
            }

        }

        try {
            ClientMovieDto movie = new ClientMovieDto(title, year, visualisationDate, points);
            ClientVirtualMovieServiceFactory.getService().addMovie(movie);
            System.out.println("The movie '" + title + "' has been added");
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
