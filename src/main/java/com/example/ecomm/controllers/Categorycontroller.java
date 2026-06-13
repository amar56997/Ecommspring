package com.example.ecomm.controllers;


import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class Categorycontroller {
     int s;
    @GetMapping
    public String getCategory() {
        return "Electronic";
    }

    @GetMapping("/count")
    public int getCategoryCount() {
        return s;
    }
}
