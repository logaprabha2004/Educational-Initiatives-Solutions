package com.company.satellite.commands;

import com.company.satellite.core.Satellite;
import com.company.satellite.exceptions.InvalidCommandException;
import com.company.satellite.exceptions.SatelliteException;

public class CommandParser {

    private final Satellite satellite;

    public CommandParser(Satellite satellite) {
        this.satellite = satellite;
    }

    public Command parse(String input) throws SatelliteException {
        if (input == null || input.isEmpty()) {
            throw new InvalidCommandException("Empty command.");
        }

        String[] parts = input.trim().split("\\s+");
        String command = parts[0].toLowerCase();

        switch (command) {
            case "rotate":
                if (parts.length != 2) {
                    throw new InvalidCommandException("rotate command requires exactly 1 parameter.");
                }
                return new RotateCommand(satellite, capitalize(parts[1]));
            case "activatepanels":
                return new ActivatePanelsCommand(satellite);
            case "deactivatepanels":
                return new DeactivatePanelsCommand(satellite);
            case "collectdata":
                return new CollectDataCommand(satellite);
            case "help":
                printHelp();
                return new NoOpCommand();
            default:
                throw new InvalidCommandException("Unknown command: " + command);
        }
    }

    private String capitalize(String input) {
        if (input == null || input.isEmpty()) return input;
        return input.substring(0,1).toUpperCase() + input.substring(1).toLowerCase();
    }

    private void printHelp() {
        System.out.println("\nAvailable commands:");
        System.out.println("  rotate <North|South|East|West>  - Rotate satellite orientation");
        System.out.println("  activatePanels                  - Activate solar panels");
        System.out.println("  deactivatePanels                - Deactivate solar panels");
        System.out.println("  collectData                    - Collect data (only if panels active)");
        System.out.println("  help                           - Show this help message");
        System.out.println("  exit                           - Exit the application\n");
    }

    // No operation command for help or no actions
    private static class NoOpCommand implements Command {
        @Override
        public void execute() { /* No operation */ }
    }
}
