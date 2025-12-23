package com.example.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

// Main class for the Eureka Server service registry
@EnableEurekaServer
@SpringBootApplication
public class EurekaServerApplication {

    // Bootstrap method for starting the Eureka server
    public static void main(String[] arguments) {
        SpringApplication.run(EurekaServerApplication.class, arguments);
    }
}