package com.hotel.demo.subsystems;

import com.hotel.demo.enums.RoomType;
import com.hotel.demo.model.Room;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final Map<String, Room> rooms = new HashMap<>();

    public RoomService() {
        initializeRooms();
    }

    private void initializeRooms() {
        RoomType[] roomTypes = {RoomType.SINGLE, RoomType.DOUBLE, RoomType.SUITE};
        double[] prices = {80.0, 120.0, 200.0};

        int counter = 1;
        for (int t = 0; t < 3; t++) {
            for (int i = 1; i <= 5; i++) {
                String id = "R" + String.format("%02d", counter);
                String number = (t + 1) + "0" + i;
                rooms.put(id, new Room(id, number, roomTypes[t], prices[t]));
                counter++;
            }
        }
    }

    public List<Room> getAvailableRooms(RoomType type) {
        return rooms.values().stream()
                .filter(r -> r.isAvailable() && (type == null || r.getType() == type))
                .collect(Collectors.toList());
    }

    public Room findById(String roomId) {
        return rooms.get(roomId);
    }

    public void reserveRoom(String roomId) {
        Room room = rooms.get(roomId);
        if (room != null) room.setAvailable(false);
    }

    public void releaseRoom(String roomId) {
        Room room = rooms.get(roomId);
        if (room != null) room.setAvailable(true);
    }
}