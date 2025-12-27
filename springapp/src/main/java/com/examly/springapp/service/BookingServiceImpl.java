package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Booking;
import com.examly.springapp.repository.BookingRepo;

@Service
public class BookingServiceImpl implements BookingService {
    
    @Autowired
    private BookingRepo bookingRepo;
    
    @Override
    public Booking addBooking(Booking booking) {
        return bookingRepo.save(booking);
    }
    
    @Override
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }
    
    @Override
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepo.findById(id);
    }
}
