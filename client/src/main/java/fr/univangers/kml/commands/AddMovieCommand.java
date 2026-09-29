package fr.univangers.kml.commands;

import java.util.List;

public class AddMovieCommand implements ICommand {
    @Override
    public void execute(String prefix, List<String> args) throws IllegalArgumentException {
        if(args.size() != 4) {
            throw new IllegalArgumentException("Correct use is \"" + prefix + " <title> <year> <visualisation_date> <points>\"");
        }

        String title = args.get(0);
        String visualisationDate = args.get(2);

        short year;
        try {
            year = (short) Integer.parseInt(args.get(1));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("<year> must be a number");
        }

        short points;
        try {
            points = (short) Integer.parseInt(args.get(3));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("<points> must be a number");
        }
        System.out.println("AddMovieCommand: " + title + ", " + year + ", " + visualisationDate + ", " + points);
    }
}
