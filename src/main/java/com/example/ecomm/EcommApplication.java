package com.example.ecomm;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommApplication {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.configure().load(); //load env variables from .env file

        dotenv.entries().forEach(entry ->
                        System.setProperty(entry.getKey(), entry.getValue()));
        SpringApplication.run(EcommApplication.class, args);
    }
}




