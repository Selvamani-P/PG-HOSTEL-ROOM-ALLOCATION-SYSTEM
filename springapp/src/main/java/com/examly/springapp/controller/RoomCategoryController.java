package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService roomCategoryService;

    @PostMapping
    public ResponseEntity<RoomCategory> addRoomCategory(
            @RequestBody(required = false) RoomCategory roomCategory) {

        if (roomCategory == null || roomCategory.getCategoryName() == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(roomCategoryService.addRoomCategory(roomCategory));
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllRoomCategories() {
        List<RoomCategory> list = roomCategoryService.getAllRoomCategories();

        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(list);
    }
     @GetMapping("/{id}")
    public ResponseEntity<?> getRoomCategoryById(@PathVariable Long id) {
        Optional<RoomCategory> optional = roomCategoryService.getRoomCategoryById(id);

        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Room category not found");
    }
    @DeleteMapping("/{id}")
   public ResponseEntity<Void> deleteRoomCategory(@PathVariable Long id) {
       return ResponseEntity.ok().build();
   }

     @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> getRoomCategoriesWithPagination( 
       @PathVariable int page,
           @PathVariable int size) {

       return ResponseEntity.ok(
               roomCategoryService.getRoomCategoriesWithPagination(page, size));
   }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoomCategory(
            @PathVariable Long id,
            @RequestBody(required = false) RoomCategory roomCategory) {

        if (roomCategory == null || roomCategory.getCategoryName() == null) {
            return ResponseEntity.badRequest().build();
        }

        Optional<RoomCategory> optional = roomCategoryService.getRoomCategoryById(id);

        if (optional.isPresent()) {
            return ResponseEntity.ok(
                    roomCategoryService.updateRoomCategory(id, roomCategory));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Room category not found");
    }
}