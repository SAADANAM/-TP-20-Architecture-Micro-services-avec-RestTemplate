package com.example.clientservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main entry point for the Client microservice
@SpringBootApplication
public class ClientApplication {

    // Application bootstrap method
    public static void main(String[] arguments) {
        SpringApplication.run(ClientApplication.class, arguments);
    }

}
