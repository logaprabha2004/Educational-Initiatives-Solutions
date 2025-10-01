package commands;

import config.OfficeConfig;
import model.Room;

public class CancelCommand implements Command {
    private Room room;
    private String user;

    public CancelCommand(int roomNumber, String user) {
        this.room = OfficeConfig.getInstance().getRoom(roomNumber);
        this.user = user;
    }

    @Override
    public void execute() {
        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }
        if (!room.isBooked()) {
            System.out.println("Room is not booked. Cannot cancel.");
            return;
        }
        if (!room.getBookedUser().equals(user)) {
            System.out.println("Cancellation denied. You did not book this room.");
            return;
        }
        room.cancelBooking();
        System.out.println("Booking cancelled successfully.");
    }
}
