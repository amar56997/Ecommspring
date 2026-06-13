package com.example.ecomm.controllers;


import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/categories")
public class Categorycontroller {
     int s;
    @GetMapping
    public String getCategory() {
        return "Electronic";
    }

    @PostMapping
    public String getpostCategory(){
        return "Post Electronics";
    }
    @GetMapping("/count")
    public int getCategoryCount() {
        return s;
    }
}
