package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Product;
import com.example.demo.service.Productservice;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private Productservice service;

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();   
    }


    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.addProduct(p);   
    }
}
