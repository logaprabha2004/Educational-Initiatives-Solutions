package observer;

import model.Room;

public interface OccupancyObserver {
    void update(Room room, int occupants);
}
