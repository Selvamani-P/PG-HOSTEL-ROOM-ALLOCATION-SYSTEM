package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory addRoomCategory(RoomCategory roomCategory);

    List<RoomCategory> getAllRoomCategories();

    Optional<RoomCategory> getRoomCategoryById(Long id);

    RoomCategory updateRoomCategory(Long id, RoomCategory roomCategory);

    Page<RoomCategory> getRoomCategoriesWithPagination(int page, int size);
}
