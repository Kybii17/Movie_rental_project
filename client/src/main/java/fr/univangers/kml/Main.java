package fr.univangers.kml;

import fr.univangers.kml.exceptions.InvalidCommandException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CommandManager commandManager = new CommandManager();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Type 'help' to know how to use commands");

        while (true) {
            System.out.print(">> ");
            if (!scanner.hasNextLine()) break;

            String command = scanner.nextLine();
            
            try {
                commandManager.execute(command);
            } catch (InvalidCommandException e) {
                System.out.println(e.getMessage());
            }
            if(!command.isEmpty()) System.out.println();
        }
        scanner.close();
    }
}
