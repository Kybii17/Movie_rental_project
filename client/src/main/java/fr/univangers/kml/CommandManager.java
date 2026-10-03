package fr.univangers.kml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import fr.univangers.kml.commands.AddMovieCommand;
import fr.univangers.kml.commands.FindMovieInformationCommand;
import fr.univangers.kml.commands.ICommand;
import fr.univangers.kml.exceptions.InvalidCommandException;

public class CommandManager {
    private final Map<String, ICommand> commands;

    public CommandManager() {
        commands = new HashMap<>();
        commands.put("help", (prefix, args) -> help());
        commands.put("exit", (prefix, args) -> System.exit(0));
        commands.put("fmi", new FindMovieInformationCommand());
        commands.put("add_movie", new AddMovieCommand());
    }

    public void help() {
        System.out.println("========== Available Commands ==========");
        System.out.println("  exit                                                      : Exits the application");
        System.out.println("  fmi <title>                                               : Searches for movie information by title");
        System.out.println("  add_movie <title> <year> <visualisation_date> <points>    : Adds a new movie to the database");
        System.out.println("========================================");
    }

    public void execute(String input) throws InvalidCommandException {
        if (input == null || input.trim().isEmpty()) {
            return;
        }

        List<String> words = new ArrayList<>();
        
        Matcher matcher = Pattern.compile("\"([^\"]+)\"|\\S+").matcher(input.trim());
        
        while (matcher.find()) {
            if (matcher.group(1) != null) {
                words.add(matcher.group(1));
            } else {
                words.add(matcher.group());
            }
        }

        if (words.isEmpty()) return;

        String prefix = words.getFirst();
        List<String> args = words.subList(1, words.size());

        ICommand command = commands.get(prefix);
        if (command != null) {
            try {
                command.execute(prefix, args);
            } catch (IllegalArgumentException e) {
                System.out.println("Arguments error : " + e.getMessage());
            }
        } else {
            throw new InvalidCommandException(prefix);
        }
    }
}
