package com.spms.payment.service;

import com.spms.payment.model.Payment;
import com.spms.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository repository;

    public Payment processPayment(Payment payment) {

        payment.setStatus("COMPLETED");
        return repository.save(payment);
    }

    public List<Payment> getPaymentsByUser(Long userId) {
        return repository.findByUserId(userId);
    }
}