package com.examly.springapp.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long bookingId;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    @ManyToOne
    private Room room;
    @ManyToOne
    private Guest guest;

    public Long getBookingId(){
        return bookingId;
    }
    public void setBookingId(Long bookingId){
        this.bookingId=bookingId;
    }

    public LocalDate getcheckInDate(){
        return checkInDate;
    }
    public void setCheckInDate(LocalDate checkInDate){
        this.checkInDate=checkInDate;
    }

    public LocalDate getcheckOutDate(){
        return checkOutDate;
    }
    public void setCheckOutDate(LocalDate checkOutDate){
        this.checkOutDate=checkOutDate;
    }

    public Room getRoom(){
        return room;
    }
    public Void setRoom(Room room){
        this.room=room;
                return null;
    }

    public Guest getGuest(){
        return guest;
    }
    public void setGuest(Guest guest){
        this.guest=guest;
    }
}
