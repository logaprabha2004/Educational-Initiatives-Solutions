package observer;

import model.Room;

public class OccupancySensor implements OccupancyObserver {
    @Override
    public void update(Room room, int occupants) {
        if (occupants >= 2) {
            System.out.println("Room " + room.getRoomNumber() + " occupancy detected: " + occupants + " persons.");
        } else {
            System.out.println("Room " + room.getRoomNumber() + " occupancy insufficient to mark as occupied.");
        }
    }
}
