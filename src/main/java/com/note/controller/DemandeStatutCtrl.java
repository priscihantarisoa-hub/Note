package com.note.controller;

import com.note.model.DemandeStatut;
import com.note.service.DemandeStatutServ;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/statut")
public class DemandeStatutCtrl {
    
    private final DemandeStatutServ demandeStatutServ;
    
    public DemandeStatutCtrl(DemandeStatutServ demandeStatutServ) {
        this.demandeStatutServ = demandeStatutServ;
    }
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("statuts", demandeStatutServ.findAll());
        return "statut/statut";
    }
    
    @GetMapping("/demande/{id}")
    public String listByDemande(@PathVariable Long id, Model model) {
        model.addAttribute("statuts", demandeStatutServ.findByDemandeId(id));
        return "statut/statut";
    }
    
    @PostMapping("/save")
    public String save(@RequestParam Long demandeId, @RequestParam String iStatut) {
        demandeStatutServ.ajouterStatut(demandeId, iStatut);
        return "redirect:/statut";
    }
}