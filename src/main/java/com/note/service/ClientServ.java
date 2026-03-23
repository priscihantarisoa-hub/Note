package com.note.service;

import com.note.model.Client;
import com.note.repository.ClientRepo;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClientServ {
    
    private final ClientRepo clientRepo;
    
    public ClientServ(ClientRepo clientRepo) {
        this.clientRepo = clientRepo;
    }
    
    public List<Client> findAll() {
        return clientRepo.findAll();
    }
    
    public Optional<Client> findById(Long id) {
        return clientRepo.findById(id);
    }
    
    public Client save(Client client) {
        return clientRepo.save(client);
    }
    
    public void delete(Long id) {
        clientRepo.deleteById(id);
    }
}