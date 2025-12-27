package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long paymentId;

    private double amount;
    private String paymentMethod;

    @ManyToOne
    private Booking booking;

    public Long getPaymentId(){
        return paymentId;
    }
    public void setPaymentId(Long paymentId){
        this.paymentId=paymentId;
    }

    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }

    public String getPaymentMethod(){
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod){
        this.paymentMethod=paymentMethod;
    }

    public Booking getBookingID(){
        return booking;
    }
    public void setBookingId(Booking booking){
        this.booking=booking;
    }
}
