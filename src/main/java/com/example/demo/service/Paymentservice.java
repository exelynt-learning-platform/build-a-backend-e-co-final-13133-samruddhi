package com.example.demo.service;

import com.example.demo.entity.Payment;
import com.example.demo.repository.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Paymentservice {

    @Autowired
    private PaymentRepository repo;

    public Payment save(Payment p) {
        return repo.save(p);
    }
}