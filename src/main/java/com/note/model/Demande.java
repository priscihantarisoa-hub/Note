package com.note.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "demande")
public class Demande {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "date_demande")
    private LocalDate date;
    
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    
    @Column(name = "lieu")
    private String lieu;
    
    @Column(name = "devis")
    private String devis;
    
    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL)
    private List<DemandeStatut> statuts;
    
    public Demande() {
    }
    
    public Demande(LocalDate date, Client client, String lieu, String devis) {
        this.date = date;
        this.client = client;
        this.lieu = lieu;
        this.devis = devis;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
    
    public String getLieu() {
        return lieu;
    }
    
    public void setLieu(String lieu) {
        this.lieu = lieu;
    }
    
    public String getDevis() {
        return devis;
    }
    
    public void setDevis(String devis) {
        this.devis = devis;
    }
}