package com.example.clientservice.controllers;

import com.example.clientservice.entities.Client;
import com.example.clientservice.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/client") // Base path for all endpoints in this controller
public class ClientController {

    @Autowired
    private ClientService clientService;

    /**
     * Retrieves the complete list of clients
     * GET /api/client
     */
    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    /**
     * Fetches a single client by their identifier
     * GET /api/client/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            Client foundClient = clientService.findById(id);
            return ResponseEntity.ok(foundClient);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erreur: " + ex.getMessage());
        }
    }

    /**
     * Creates a new client entry
     * POST /api/client
     */
    @PostMapping
    public ResponseEntity<Client> save(@RequestBody Client clientData) {
        Client persistedClient = clientService.addClient(clientData);
        return ResponseEntity.status(HttpStatus.CREATED).body(persistedClient);
    }
}