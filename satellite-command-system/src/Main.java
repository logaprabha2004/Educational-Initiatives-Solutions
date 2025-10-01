import com.company.satellite.core.Satellite;
import com.company.satellite.commands.Command;
import com.company.satellite.commands.CommandParser;
import com.company.satellite.exceptions.SatelliteException;
import com.company.satellite.logger.AppLogger;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppLogger logger = AppLogger.getInstance();
        Satellite satellite = new Satellite();
        CommandParser parser = new CommandParser(satellite);

        logger.info("Satellite Command System Started.");
        System.out.println("Welcome to Satellite Command System.");
        System.out.println("Type 'help' to see available commands.");
        System.out.println("Type 'exit' to quit.");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\n$ ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                logger.info("Session ended by user.");
                break;
            }

            try {
                Command command = parser.parse(input);
                command.execute();
                satellite.printStatus();
            } catch (SatelliteException e) {
                logger.error(e.getMessage());
                System.out.println("[ERROR] " + e.getMessage());
            } catch (Exception e) {
                logger.error("Unexpected error: " + e.getMessage());
                System.out.println("[ERROR] Unexpected error occurred.");
            }
        }
        scanner.close();
        logger.info("Satellite Command System Shutdown.");
    }
}
