package observer;

import model.Room;

public class ACController implements OccupancyObserver {
    @Override
    public void update(Room room, int occupants) {
        if (occupants >= 2) {
            room.setAcOn(true);
            System.out.println("AC turned ON for Room " + room.getRoomNumber());
        } else {
            room.setAcOn(false);
            System.out.println("AC turned OFF for Room " + room.getRoomNumber());
        }
    }
}
