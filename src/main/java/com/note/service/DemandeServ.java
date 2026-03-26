package com.note.service;

import com.note.model.Demande;
import com.note.repository.DemandeRepo;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DemandeServ {
    
    private final DemandeRepo demandeRepo;
    
    public DemandeServ(DemandeRepo demandeRepo) {
        this.demandeRepo = demandeRepo;
    }
    
    public List<Demande> findAll() {
        return demandeRepo.findAll();
    }
    
    public Optional<Demande> findById(Long id) {
        return demandeRepo.findById(id);
    }
    
    public Demande save(Demande demande) {
        return demandeRepo.save(demande);
    }
    
    public void delete(Long id) {
        demandeRepo.deleteById(id);
    }
    
    // Rechercher par ID (pour autocomplete)
    public List<Demande> searchById(String id) {
        try {
            Long demandeId = Long.parseLong(id);
            return demandeRepo.findByIdExact(demandeId);
        } catch (NumberFormatException e) {
            return List.of();
        }
    }
}