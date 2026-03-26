package com.note.service;

import com.note.model.Devis;
import com.note.model.DetailsDevis;
import com.note.repository.DevisRepo;
import com.note.repository.DetailsDevisRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class DevisServ {
    
    private final DevisRepo devisRepo;
    private final DetailsDevisRepo detailsDevisRepo;
    
    public DevisServ(DevisRepo devisRepo, DetailsDevisRepo detailsDevisRepo) {
        this.devisRepo = devisRepo;
        this.detailsDevisRepo = detailsDevisRepo;
    }
    
    public List<Devis> findAll() {
        return devisRepo.findAll();
    }
    
    public Devis findById(Long id) {
        return devisRepo.findById(id).orElse(null);
    }
    
    @Transactional
    public Devis save(Devis devis) {
        // Calculer le montant total
        double total = 0;
        if (devis.getDetailsDevis() != null) {
            for (DetailsDevis detail : devis.getDetailsDevis()) {
                if (detail.getMontant() != null) {
                    total += detail.getMontant();
                }
                detail.setDevis(devis);
            }
        }
        devis.setMontantTotal(total);
        return devisRepo.save(devis);
    }
    
    @Transactional
    public void delete(Long id) {
        Devis devis = findById(id);
        if (devis != null) {
            // Supprimer d'abord les détails
            if (devis.getDetailsDevis() != null) {
                detailsDevisRepo.deleteAll(devis.getDetailsDevis());
            }
            devisRepo.delete(devis);
        }
    }
    
    public List<Devis> findByDemandeId(Long demandeId) {
        return devisRepo.findAll().stream()
            .filter(d -> d.getDemande() != null && d.getDemande().getId().equals(demandeId))
            .toList();
    }
}