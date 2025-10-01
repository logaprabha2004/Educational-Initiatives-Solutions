package observer;

import model.Room;

public class LightController implements OccupancyObserver {
    @Override
    public void update(Room room, int occupants) {
        if (occupants >= 2) {
            room.setLightsOn(true);
            System.out.println("Lights turned ON for Room " + room.getRoomNumber());
        } else {
            room.setLightsOn(false);
            System.out.println("Lights turned OFF for Room " + room.getRoomNumber());
        }
    }
}
