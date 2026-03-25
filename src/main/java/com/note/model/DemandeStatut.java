package com.note.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "demande_statut")
public class DemandeStatut {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "id_demande")
    private Demande demande;
    
    @Column(name = "i_statut")
    private String iStatut;
    
    @Column(name = "date_statut")
    private LocalDate date;
    
    public DemandeStatut() {
    }
    
    public DemandeStatut(Demande demande, String iStatut, LocalDate date) {
        this.demande = demande;
        this.iStatut = iStatut;
        this.date = date;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Demande getDemande() {
        return demande;
    }
    
    public void setDemande(Demande demande) {
        this.demande = demande;
    }
    
    public String getIStatut() {
        return iStatut;
    }
    
    public void setIStatut(String iStatut) {
        this.iStatut = iStatut;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
}