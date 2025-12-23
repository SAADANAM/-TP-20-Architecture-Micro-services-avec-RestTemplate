package com.example.clientservice.repositories;

import com.example.clientservice.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Indicates this interface is a Spring Data repository component
public interface ClientRepository extends JpaRepository<Client, Long> {
    // JpaRepository provides standard CRUD operations out of the box:
    // save(), findById(), findAll(), deleteById(), etc.

    // Custom query methods can be defined here if needed, for example:
    // List<Client> findByNomContaining(String nom);
}