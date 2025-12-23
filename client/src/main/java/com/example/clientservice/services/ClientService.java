package com.example.clientservice.services;

import com.example.clientservice.entities.Client;
import com.example.clientservice.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marks this class as a Spring service component
public class ClientService {

    @Autowired // Dependency injection for the repository
    private ClientRepository repository;

    /**
     * Retrieves all clients from the database
     * 
     * @return List containing all client records
     */
    public List<Client> findAll() {
        return repository.findAll();
    }

    /**
     * Fetches a client by their unique identifier
     * 
     * @param clientId The identifier of the client to retrieve
     * @return The matching client entity
     * @throws Exception If no client exists with the given ID
     */
    public Client findById(Long clientId) throws Exception {
        return repository.findById(clientId)
                .orElseThrow(() -> new Exception("Client non trouvé avec l'ID: " + clientId));
    }

    /**
     * Persists a new client or updates an existing one
     * 
     * @param clientEntity The client data to save
     * @return The saved client with generated ID if new
     */
    public Client addClient(Client clientEntity) {
        return repository.save(clientEntity);
    }

    // Additional business logic methods can be added here
}