package com.note.controller;

import com.note.model.*;
import com.note.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/devis")
public class DevisCtrl {
    
    private final DevisServ devisServ;
    private final TypeDevisServ typeDevisServ;
    private final DemandeServ demandeServ;
    
    public DevisCtrl(DevisServ devisServ, TypeDevisServ typeDevisServ, DemandeServ demandeServ) {
        this.devisServ = devisServ;
        this.typeDevisServ = typeDevisServ;
        this.demandeServ = demandeServ;
    }
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("devis", devisServ.findAll());
        return "devis/devis";
    }
    
    @GetMapping("/new")
    public String newDevis(Model model) {
        List<Demande> demandes = demandeServ.findAll();
        model.addAttribute("demandes", demandes);
        model.addAttribute("typeDevis", typeDevisServ.findAll());
        
        Devis devis = new Devis();
        devis.setDetailsDevis(new ArrayList<>());
        devis.setDate(LocalDate.now());
        model.addAttribute("devis", devis);
        
        return "devis/form";
    }
    
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Devis devis = devisServ.findById(id);
        if (devis == null) {
            return "redirect:/devis";
        }
        
        model.addAttribute("devis", devis);
        model.addAttribute("demandes", demandeServ.findAll());
        model.addAttribute("typeDevis", typeDevisServ.findAll());
        
        return "devis/form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Devis devis, 
                       @RequestParam(required = false) Long demandeId,
                       @RequestParam(required = false) Long typeDevisId,
                       @RequestParam(required = false) String nomClient,
                       @RequestParam(required = false) String adresse,
                       @RequestParam(required = false) String telephone,
                       @RequestParam(required = false) String[] detailsLibelle,
                       @RequestParam(required = false) String[] detailsPrix,
                       @RequestParam(required = false) String[] detailsQte,
                       @RequestParam(required = false) String[] detailsMontant) {
        
        // Créer la liste des détails
        List<DetailsDevis> listeDetails = new ArrayList<>();
        if (detailsLibelle != null) {
            for (int i = 0; i < detailsLibelle.length; i++) {
                if (detailsLibelle[i] != null && !detailsLibelle[i].isEmpty()) {
                    DetailsDevis detail = new DetailsDevis();
                    detail.setLibelle(detailsLibelle[i]);
                    detail.setPrixUnitaire(Double.parseDouble(detailsPrix[i]));
                    detail.setQuantite(Integer.parseInt(detailsQte[i]));
                    detail.setMontant(Double.parseDouble(detailsMontant[i]));
                    listeDetails.add(detail);
                }
            }
        }
        devis.setDetailsDevis(listeDetails);
        
        // Lier la demande
        if (demandeId != null) {
            demandeServ.findById(demandeId).ifPresent(demande -> {
                devis.setDemande(demande);
            });
        }
        
        // Lier le type de devis
        if (typeDevisId != null) {
            TypeDevis typeDevis = typeDevisServ.findById(typeDevisId);
            devis.setTypeDevis(typeDevis);
        }
        
        // Sauvegarder le devis
        devisServ.save(devis);
        
        return "redirect:/devis";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        devisServ.delete(id);
        return "redirect:/devis";
    }
    
    // API AJAX pour rechercher les demandes par ID
    @GetMapping("/api/demande/search")
    @ResponseBody
    public String searchDemandes(@RequestParam String q) {
        try {
            Long id = Long.parseLong(q);
            return demandeServ.findById(id)
                .map(d -> "[{\"id\":" + d.getId() + ",\"lieu\":\"" + d.getLieu() + "\",\"date\":\"" + d.getDate() + "\"}]")
                .orElse("[]");
        } catch (NumberFormatException e) {
            return "[]";
        }
    }
    
    // API AJAX pour obtenir les infos d'une demande
    @GetMapping("/api/demande/{id}")
    @ResponseBody
    public String getDemandeInfo(@PathVariable Long id) {
        return demandeServ.findById(id)
            .map(d -> "{\"lieu\":\"" + d.getLieu() + "\",\"date\":\"" + d.getDate() + "\"}")
            .orElse("{}");
    }
}