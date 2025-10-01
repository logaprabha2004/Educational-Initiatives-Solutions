package commands;

import config.OfficeConfig;
import model.Room;

import java.time.LocalTime;

public class BookingCommand implements Command {
    private Room room;
    private LocalTime startTime;
    private int durationMinutes;
    private String user;

    public BookingCommand(int roomNumber, LocalTime startTime, int durationMinutes, String user) {
        this.room = OfficeConfig.getInstance().getRoom(roomNumber);
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.user = user;
    }

    @Override
    public void execute() {
        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }
        if (room.isBookedDuring(startTime, durationMinutes)) {
            System.out.println("Room is already booked during this time.");
            return;
        }
        room.book(startTime, durationMinutes, user);
        System.out.println("Room booked from " + startTime + " for " + durationMinutes + " minutes.");
    }
}
