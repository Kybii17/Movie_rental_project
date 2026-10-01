package fr.univangers.kml.commands;

import java.util.List;

public interface ICommand {
    void execute(String prefix, List<String> args) throws IllegalArgumentException;
}
