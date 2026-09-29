package fr.univangers.kml.commands;

import java.util.List;

public class FindMovieInformationCommand implements ICommand {
    @Override
    public void execute(String prefix, List<String> args) throws IllegalArgumentException {
        if(args.size() != 1) {
            throw new IllegalArgumentException("Correct use is \"" + prefix + " <title>\"");
        }

        String title = args.getFirst();
        System.out.println("FindMovieInformationCommand: " + title);
    }
}
