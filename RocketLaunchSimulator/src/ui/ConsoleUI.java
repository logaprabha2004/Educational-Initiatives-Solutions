package ui;

import models.Rocket;
import models.TelemetrySystem;
import models.FileLoggerObserver;
import patterns.*;
import java.util.Scanner;

public class ConsoleUI {
    private Rocket rocket = MissionControl.getInstance().getRocket();
    private Scanner scanner = new Scanner(System.in);
    private boolean running = true;

    public void start() {
        rocket.addObserver(new TelemetrySystem());
        rocket.addObserver(new FileLoggerObserver());

        System.out.println("\n--- Rocket Launch Simulator (Pro Version) ---");

        while (running) {
            System.out.println("\nCommands: start_checks | launch | fast_forward X | status | abort | emergency_shutdown | exit");
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            try {
                if (input.equals("exit")) running = false;
                else if (input.equals("start_checks")) new LaunchCommands.StartChecks(rocket).execute();
                else if (input.equals("launch")) new LaunchCommands.Launch(rocket).execute();
                else if (input.startsWith("fast_forward")) {
                    int sec = Integer.parseInt(input.split(" ")[1]);
                    new LaunchCommands.FastForward(rocket, sec).execute();
                }
                else if (input.equals("status")) new LaunchCommands.Status(rocket).execute();
                else if (input.equals("abort")) new LaunchCommands.Abort(rocket).execute();
                else if (input.equals("emergency_shutdown")) new LaunchCommands.EmergencyShutdown(rocket).execute();
                else System.out.println("Invalid command!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Simulator shutting down. Goodbye.");
    }
}
