package com.example.clientservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Designates this class as a JPA entity
@Data // Provides getters, setters, toString, equals and hashCode
@NoArgsConstructor // Creates a default constructor without parameters
@AllArgsConstructor // Creates a constructor with all fields as parameters
public class Client {

    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment strategy
    private Long id;

    private String nom; // Client name field
    private Float age; // Client age field

    // Lombok automatically generates accessor methods and constructors
}