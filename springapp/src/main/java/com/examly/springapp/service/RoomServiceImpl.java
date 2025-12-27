package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepo roomRepo;

    @Override
    public Room addRoom(Room room) {
        return roomRepo.save(room);
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    @Override
    public Optional<Room> getRoomById(Long id) {
        return roomRepo.findById(id);
    }

    @Override
    public Room updateRoom(Long id, Room room) {
        Room existing = roomRepo.findById(id).get();
        existing.setRoomID(room.getRoomNumber());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setAvailable(room.isAvailable());
        existing.setRoomCategory(room.getRoomCtegory());
        return roomRepo.save(existing);
    }

    @Override
    public List<Room> getRoomsByCategoryName(String categoryName) {
        return roomRepo.findByRoomCategoryCategoryName(categoryName);
    }
    @Override
    public List<Room> getRoomsByRoomNumber(String roomNumber) {
        return roomRepo.findByRoomNumber(roomNumber);
    }
}
