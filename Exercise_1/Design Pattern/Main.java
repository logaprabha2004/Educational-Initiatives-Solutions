import behavioral.strategy.*;
import behavioral.observer.*;
import creational.singleton.*;
import creational.factory.*;
import structural.adapter.*;
import structural.decorator.*;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        System.out.println("=======================================");
        System.out.println("      WELCOME TO DESIGN PATTERNS APP   ");
        System.out.println("=======================================\n");

        while (!exit) {
            displayMenu();
            int choice = getIntInput("Select an option: ");

            switch (choice) {
                case 1 -> runStrategyPattern();
                case 2 -> runObserverPattern();
                case 3 -> runSingletonPattern();
                case 4 -> runFactoryPattern();
                case 5 -> runAdapterPattern();
                case 6 -> runDecoratorPattern();
                case 7 -> {
                    System.out.println("\nThank you for using the Design Patterns App!");
                    exit = true;
                }
                default -> System.out.println("***Invalid choice! Please try again***");
            }

            System.out.println("\n---------------------------------------\n");
        }
        sc.close();
    }

    private static void displayMenu() {
        System.out.println("Choose Design Pattern to run:");
        System.out.println("1. Strategy Pattern (Payment)");
        System.out.println("2. Observer Pattern (Weather Station)");
        System.out.println("3. Singleton Pattern (Logger)");
        System.out.println("4. Factory Pattern (Shape Drawing)");
        System.out.println("5. Adapter Pattern (Media Player)");
        System.out.println("6. Decorator Pattern (Notifications)");
        System.out.println("7. Exit");
    }

    // ===== Strategy Pattern =====
    private static void runStrategyPattern() {
        System.out.println("\n--- STRATEGY PATTERN ---");
        System.out.println("Select Payment Method: 1 = Credit Card, 2 = UPI");
        int payChoice = getIntInput("Your choice: ");
        PaymentStrategy strategy = (payChoice == 1) ? new CreditCardPayment() : new UpiPayment();
        PaymentContext payment = new PaymentContext(strategy);
        double amount = getDoubleInput("Enter amount to pay: ₹");
        payment.pay(amount);
    }

    // ===== Observer Pattern =====
    private static void runObserverPattern() {
        System.out.println("\n--- OBSERVER PATTERN ---");
        WeatherStation station = new WeatherStation();
        station.addObserver(new PhoneDisplay());
        station.addObserver(new TvDisplay());
        int temp = getIntInput("Enter current temperature: ");
        station.setTemperature(temp);
    }

    // ===== Singleton Pattern =====
    private static void runSingletonPattern() {
        System.out.println("\n--- SINGLETON PATTERN ---");
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        logger1.log("Singleton Logger works. logger1 == logger2? " + (logger1 == logger2));
    }

    // ===== Factory Pattern =====
    private static void runFactoryPattern() {
        System.out.println("\n--- FACTORY PATTERN ---");
        System.out.println("Select Shape to draw: 1 = Circle, 2 = Square");
        int shapeChoice = getIntInput("Your choice: ");
        Shape shape = (shapeChoice == 1) ? ShapeFactory.createShape("circle") : ShapeFactory.createShape("square");
        shape.draw();
    }

    // ===== Adapter Pattern =====
    private static void runAdapterPattern() {
        System.out.println("\n--- ADAPTER PATTERN ---");
        System.out.println("Select Media Type: 1 = MP3, 2 = MP4");
        int mediaChoice = getIntInput("Your choice: ");
        sc.nextLine(); // consume newline
        MediaPlayer player = (mediaChoice == 1) ? new MediaAdapter("mp3") : new MediaAdapter("mp4");
        System.out.print("Enter filename to play: ");
        String filename = sc.nextLine();
        player.play(filename);
    }

    // ===== Decorator Pattern =====
    private static void runDecoratorPattern() {
        System.out.println("\n--- DECORATOR PATTERN ---");
        Notifier baseNotifier = new EmailNotifier();
        System.out.print("Do you want WhatsApp notification as well? (y/n): ");
        String choice = sc.next();
        sc.nextLine(); // consume newline
        Notifier notifier = choice.equalsIgnoreCase("y") ? new WhatsAppDecorator(baseNotifier) : baseNotifier;
        System.out.print("Enter message to send: ");
        String message = sc.nextLine();
        notifier.send(message);
    }

    // ===== Helper Methods =====
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) return sc.nextInt();
            System.out.println("***Invalid input! Please enter a number***");
            sc.next(); // consume invalid input
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) return sc.nextDouble();
            System.out.println("***Invalid input! Please enter a valid amount***");
            sc.next(); // consume invalid input
        }
    }
}
