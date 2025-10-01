package config;

import model.Room;
import service.UserAuth;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

public class OfficeConfig {
    private static OfficeConfig instance;
    private Map<Integer, Room> rooms = new HashMap<>();
    private UserAuth userAuth = new UserAuth();

    private OfficeConfig() { }

    public static synchronized OfficeConfig getInstance() {
        if (instance == null) {
            instance = new OfficeConfig();
        }
        return instance;
    }

    public void configureRooms(int count) {
        rooms.clear();
        for (int i = 1; i <= count; i++) {
            rooms.put(i, new Room(i));
        }
        System.out.println("Office configured with " + count + " meeting rooms: Room 1 to Room " + count + ".");
    }

    public Room getRoom(int roomNumber) {
        return rooms.get(roomNumber);
    }

    public Collection<Room> getAllRooms() {
        return rooms.values();
    }

    public UserAuth getUserAuth() {
        return userAuth;
    }
}
