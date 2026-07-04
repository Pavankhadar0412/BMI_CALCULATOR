package com.clinic.bmi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the BMI & Cardiometabolic Risk Classifier application.
 * Run this class to start the server (default port 8080).
 */
@SpringBootApplication
public class BmiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BmiApplication.class, args);
    }
}
