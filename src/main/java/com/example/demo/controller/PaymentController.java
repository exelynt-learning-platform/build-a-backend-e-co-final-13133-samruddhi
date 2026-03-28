package com.example.demo.controller;

import com.example.demo.entity.Payment;
import com.example.demo.service.Paymentservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@CrossOrigin
public class PaymentController {

    @Autowired
    private Paymentservice service;

    @PostMapping
    public Payment pay(@RequestBody Payment payment) {

        payment.setStatus("SUCCESS"); 

        return service.save(payment);
    }
}