package com.note.service;

import com.note.model.DemandeStatut;
import com.note.model.Demande;
import com.note.repository.DemandeStatutRepo;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DemandeStatutServ {
    
    private final DemandeStatutRepo demandeStatutRepo;
    
    public DemandeStatutServ(DemandeStatutRepo demandeStatutRepo) {
        this.demandeStatutRepo = demandeStatutRepo;
    }
    
    public List<DemandeStatut> findAll() {
        return demandeStatutRepo.findAll();
    }
    
    public List<DemandeStatut> findByDemandeId(Long demandeId) {
        return demandeStatutRepo.findByDemandeId(demandeId);
    }
    
    public Optional<DemandeStatut> findById(Long id) {
        return demandeStatutRepo.findById(id);
    }
    
    public DemandeStatut save(DemandeStatut demandeStatut) {
        return demandeStatutRepo.save(demandeStatut);
    }
    
    // Méthode pour ajouter un statut automatiquement après la création d'une demande
    public DemandeStatut ajouterStatutInitial(Demande demande, String statut) {
        DemandeStatut ds = new DemandeStatut();
        ds.setDemande(demande);
        ds.setIStatut(statut);
        ds.setDate(LocalDate.now());
        return demandeStatutRepo.save(ds);
    }
    
    // Méthode pour ajouter un nouveau statut à une demande
    public DemandeStatut ajouterStatut(Long demandeId, String iStatut) {
        DemandeStatut ds = new DemandeStatut();
        Demande demande = new Demande();
        demande.setId(demandeId);
        ds.setDemande(demande);
        ds.setIStatut(iStatut);
        ds.setDate(LocalDate.now());
        return demandeStatutRepo.save(ds);
    }
    
    public void delete(Long id) {
        demandeStatutRepo.deleteById(id);
    }
}