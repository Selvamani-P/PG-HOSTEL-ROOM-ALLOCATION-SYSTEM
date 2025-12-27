package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room room) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.addRoom(room));
    }
    @GetMapping("/number/{roomNumber}")
public ResponseEntity<?> getRoomsByRoomNumber(@PathVariable String roomNumber) {
    List<Room> rooms = roomService.getRoomsByRoomNumber(roomNumber);

    if (rooms.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No room found with number: " + roomNumber);
    }
    return ResponseEntity.ok(rooms);
}

    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }
    @GetMapping("/category/{categoryName}")
public ResponseEntity<List<Room>> getRoomsByCategoryName(
        @PathVariable String categoryName) {

    return ResponseEntity.ok(
            roomService.getRoomsByCategoryName(categoryName));
}


    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomById(@PathVariable Long id) {
        Optional<Room> optional = roomService.getRoomById(id);
        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id, @RequestBody Room room) {
        return ResponseEntity.ok(roomService.updateRoom(id, room));
    }
}
