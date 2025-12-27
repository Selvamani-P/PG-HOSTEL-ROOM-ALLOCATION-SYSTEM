package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepo;

@Service
public class PaymentServiceImpl implements PaymentService {
    
    @Autowired
    private PaymentRepo paymentRepo;
    
    @Override
    public Payment addPayment(Payment payment) {
        return paymentRepo.save(payment);
    }
    
    @Override
    public List<Payment> getAllPayments() {
        return paymentRepo.findAll();
    }
    
    @Override
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepo.findById(id);
    }
}
