package com.example.ecomm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommApplication{

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.configure().load(); //load env variables from .env file
        dotenv.entries().foreach(Dotenv entry  -> System.setProperty(entry.getkey(),entry.getvalue()));
        SpringApplication.run(EcommApplication.class, args);}



}
