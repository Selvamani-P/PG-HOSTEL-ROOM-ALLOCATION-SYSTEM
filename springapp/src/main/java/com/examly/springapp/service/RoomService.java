package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Room;

public interface RoomService {

    Room addRoom(Room room);

    List<Room> getAllRooms();

    Optional<Room> getRoomById(Long id);

    Room updateRoom(Long id, Room room);

    List<Room> getRoomsByCategoryName(String categoryName);
    List<Room> getRoomsByRoomNumber(String roomNumber);
}
