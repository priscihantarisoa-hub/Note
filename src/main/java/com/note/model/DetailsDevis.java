package com.note.model;

import jakarta.persistence.*;

@Entity
@Table(name = "details_devis")
public class DetailsDevis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "libelle", length = 255)
    private String libelle;
    
    @Column(name = "prix_unitaire")
    private Double prixUnitaire;
    
    @Column(name = "quantite")
    private Integer quantite;
    
    @Column(name = "montant")
    private Double montant;
    
    @ManyToOne
    @JoinColumn(name = "devis_id")
    private Devis devis;
    
    public DetailsDevis() {}
    
    public DetailsDevis(String libelle, Double prixUnitaire, Integer quantite) {
        this.libelle = libelle;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
        this.montant = prixUnitaire * quantite;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    
    public Double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(Double prixUnitaire) { 
        this.prixUnitaire = prixUnitaire;
        recalculerMontant();
    }
    
    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { 
        this.quantite = quantite;
        recalculerMontant();
    }
    
    public Double getMontant() { return montant; }
    public void setMontant(Double montant) { this.montant = montant; }
    
    public Devis getDevis() { return devis; }
    public void setDevis(Devis devis) { this.devis = devis; }
    
    private void recalculerMontant() {
        if (prixUnitaire != null && quantite != null) {
            this.montant = prixUnitaire * quantite;
        }
    }
}