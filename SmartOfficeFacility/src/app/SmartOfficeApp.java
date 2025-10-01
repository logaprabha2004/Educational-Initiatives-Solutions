package app;

import config.OfficeConfig;
import commands.BookingCommand;
import commands.CancelCommand;
import model.Room;
import observer.ACController;
import observer.LightController;
import observer.OccupancyObserver;
import observer.OccupancySensor;
import service.NotificationService;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SmartOfficeApp {

    private static Scanner scanner = new Scanner(System.in);
    private static OfficeConfig officeConfig = OfficeConfig.getInstance();
    private static NotificationService notificationService = new NotificationService();

    public static void main(String[] args) {

        System.out.println("Welcome to Smart Office Facility Application.");

        while (true) {
            printCommands();
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()) continue;
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }
            processCommand(input);
            autoReleaseRooms();
        }
    }

    private static void printCommands() {
        System.out.println("\nCommands:");
        System.out.println("login <username> <password>");
        System.out.println("logout");
        System.out.println("config room count <number>");
        System.out.println("config room max capacity <room_number> <capacity>");
        System.out.println("block room <room_number> <HH:mm> <duration>");
        System.out.println("cancel room <room_number>");
        System.out.println("add occupant <room_number> <count>");
        System.out.println("room status <room_number>");
        System.out.println("usage stats");
        System.out.println("exit");
        System.out.print("Enter command: ");
    }

    private static void processCommand(String input) {
        String[] tokens = input.split("\\s+");
        if (tokens.length == 0) return;
        try {
            switch (tokens[0].toLowerCase()) {
                case "login":
                    if (tokens.length < 3) {
                        System.out.println("Usage: login <username> <password>");
                        return;
                    }
                    officeConfig.getUserAuth().login(tokens[1], tokens[2]);
                    break;

                case "logout":
                    officeConfig.getUserAuth().logout();
                    break;

                case "config":
                    processConfig(tokens);
                    break;

                case "block":
                    processBlock(tokens);
                    break;

                case "cancel":
                    processCancel(tokens);
                    break;

                case "add":
                    processAddOccupant(tokens);
                    break;

                case "room":
                    processRoomStatus(tokens);
                    break;

                case "usage":
                    showUsageStats();
                    break;

                default:
                    System.out.println("Unknown command.");
            }
        } catch (Exception e) {
            System.out.println("Error processing command: " + e.getMessage());
        }
    }

    private static void processConfig(String[] tokens) {
        if (!officeConfig.getUserAuth().isLoggedIn()) {
            System.out.println("Login required for config commands.");
            return;
        }
        if (tokens.length < 4) {
            System.out.println("Invalid config command.");
            return;
        }
        if (tokens[1].equalsIgnoreCase("room")) {
            if (tokens[2].equalsIgnoreCase("count")) {
                int count = Integer.parseInt(tokens[3]);
                officeConfig.configureRooms(count);
                for (Room r : officeConfig.getAllRooms()) {
                    r.addObserver(new OccupancySensor());
                    r.addObserver(new LightController());
                    r.addObserver(new ACController());
                }
            } else if (tokens[2].equalsIgnoreCase("max") && tokens.length >= 6 && tokens[3].equalsIgnoreCase("capacity")) {
                int roomNum = Integer.parseInt(tokens[4]);
                int capacity = Integer.parseInt(tokens[5]);
                Room room = officeConfig.getRoom(roomNum);
                if (room == null) {
                    System.out.println("Room does not exist.");
                    return;
                }
                room.setMaxCapacity(capacity);
                System.out.println("Room " + roomNum + " capacity set to " + capacity);
            } else {
                System.out.println("Unsupported config command.");
            }
        }
    }

    private static void processBlock(String[] tokens) {
        if (!officeConfig.getUserAuth().isLoggedIn()) {
            System.out.println("Login required to book rooms.");
            return;
        }
        if (tokens.length < 5) {
            System.out.println("Usage: block room <room_number> <HH:mm> <duration>");
            return;
        }
        int roomNum = Integer.parseInt(tokens[2]);
        LocalTime startTime = LocalTime.parse(tokens[3], DateTimeFormatter.ofPattern("HH:mm"));
        int duration = Integer.parseInt(tokens[4]);
        BookingCommand cmd = new BookingCommand(roomNum, startTime, duration, officeConfig.getUserAuth().getCurrentUser());
        cmd.execute();
    }

    private static void processCancel(String[] tokens) {
        if (!officeConfig.getUserAuth().isLoggedIn()) {
            System.out.println("Login required to cancel bookings.");
            return;
        }
        if (tokens.length < 3) {
            System.out.println("Usage: cancel room <room_number>");
            return;
        }
        int roomNum = Integer.parseInt(tokens[2]);
        CancelCommand cmd = new CancelCommand(roomNum, officeConfig.getUserAuth().getCurrentUser());
        cmd.execute();
    }

    private static void processAddOccupant(String[] tokens) {
        if (tokens.length < 4) {
            System.out.println("Usage: add occupant <room_number> <count>");
            return;
        }
        int roomNum = Integer.parseInt(tokens[2]);
        int count = Integer.parseInt(tokens[3]);
        Room room = officeConfig.getRoom(roomNum);
        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }
        room.addOccupants(count);
        if (count >= 2) {
            System.out.println("Room " + roomNum + " is now occupied by " + count + " persons. AC and lights turned on.");
        } else {
            System.out.println("Room " + roomNum + " is now unoccupied. AC and lights turned off.");
        }
    }

    private static void processRoomStatus(String[] tokens) {
        if (tokens.length < 3) {
            System.out.println("Usage: room status <room_number>");
            return;
        }
        int roomNum = Integer.parseInt(tokens[2]);
        Room room = officeConfig.getRoom(roomNum);
        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }
        System.out.println("Room " + roomNum + " status:");
        System.out.println("Booked: " + (room.isBooked() ? "Yes by " + room.getBookedUser() : "No"));
        System.out.println("Occupants: " + room.getOccupants());
        System.out.println("Lights On: " + (room.isLightsOn() ? "Yes" : "No"));
        System.out.println("AC On: " + (room.isAcOn() ? "Yes" : "No"));
    }

    private static void showUsageStats() {
        System.out.println("Usage Statistics:");
        for (Room room : officeConfig.getAllRooms()) {
            System.out.println("Room " + room.getRoomNumber() + ": Bookings count = " + room.getUsageStats().getBookingCount());
        }
    }

    private static void autoReleaseRooms() {
        LocalDateTime now = LocalDateTime.now();
        for (Room room : officeConfig.getAllRooms()) {
            if (room.isBooked() && room.getOccupants() < 2 && room.getLastUnoccupiedTime() != null) {
                Duration idle = Duration.between(room.getLastUnoccupiedTime(), now);
                if (idle.toMinutes() >= 5) {
                    String user = room.getBookedUser();
                    room.cancelBooking();
                    room.setLightsOn(false);
                    room.setAcOn(false);
                    notificationService.notifyUser(user, "Booking for Room " + room.getRoomNumber() + " has been automatically released due to no occupancy.");
                    System.out.println("Room " + room.getRoomNumber() + " booking released automatically.");
                }
            }
        }
    }
}
