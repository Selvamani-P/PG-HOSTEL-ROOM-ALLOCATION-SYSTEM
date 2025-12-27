package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo roomCategoryRepo;

    @Override
    public RoomCategory addRoomCategory(RoomCategory roomCategory) {
        return roomCategoryRepo.save(roomCategory);
    }

    @Override
    public List<RoomCategory> getAllRoomCategories() {
        return roomCategoryRepo.findAll();
    }

    @Override
    public Optional<RoomCategory> getRoomCategoryById(Long id) {
        return roomCategoryRepo.findById(id);
    }

    @Override
    public RoomCategory updateRoomCategory(Long id, RoomCategory roomCategory) {
        RoomCategory existing = roomCategoryRepo.findById(id).get();
        existing.setCategoryName(roomCategory.getCategoryName());
        return roomCategoryRepo.save(existing);
    }

    @Override
    public Page<RoomCategory> getRoomCategoriesWithPagination(int page, int size) {
        return roomCategoryRepo.findAll(PageRequest.of(page, size));
    }
}
