package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpApiApplication {

    public static void main(String[] args) {

        SpringApplication.run(SpApiApplication.class, args);

        System.out.println("Application Running Successfully");
        System.out.println("Server Running at : http://localhost:8080");
    }
}