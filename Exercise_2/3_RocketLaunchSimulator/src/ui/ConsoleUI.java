package ui;

import models.Rocket;
import patterns.*;
import patterns.CommandExecutionException;
import java.util.Scanner;

public class ConsoleUI {
    private Rocket rocket = MissionControl.getInstance().getRocket();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        rocket.addObserver(new TelemetrySystem());
        System.out.println("\n--- Rocket Launch Simulator ---");

        while (true) {
            System.out.println("\nCommands: start_checks | launch | fast_forward X | exit");
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting simulator. Goodbye.");
                break;
            }

            try {
                if (input.equalsIgnoreCase("start_checks")) {
                    new LaunchCommands.StartChecks(rocket).execute();
                } else if (input.equalsIgnoreCase("launch")) {
                    new LaunchCommands.Launch(rocket).execute();
                } else if (input.toLowerCase().startsWith("fast_forward")) {
                    String[] parts = input.split("\\s+");
                    if (parts.length != 2) {
                        System.out.println("Invalid fast_forward command usage. Use: fast_forward X");
                        continue;
                    }
                    int seconds = Integer.parseInt(parts[1]);
                    new LaunchCommands.FastForward(rocket, seconds).execute();
                } else {
                    System.out.println("Invalid command! Please try again.");
                }
            } catch (CommandExecutionException e) {
                System.out.println("Command Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Number of seconds must be an integer.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}
