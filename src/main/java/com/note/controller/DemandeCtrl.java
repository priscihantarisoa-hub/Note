package com.note.controller;

import com.note.model.Demande;
import com.note.model.Client;
import com.note.service.DemandeServ;
import com.note.service.ClientServ;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/demande")
public class DemandeCtrl {
    
    private final DemandeServ demandeServ;
    private final ClientServ clientServ;
    
    public DemandeCtrl(DemandeServ demandeServ, ClientServ clientServ) {
        this.demandeServ = demandeServ;
        this.clientServ = clientServ;
    }
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("demandes", demandeServ.findAll());
        return "demande/demande";
    }
    
    @GetMapping("/new")
    public String newDemande(Model model) {
        model.addAttribute("demande", new Demande());
        model.addAttribute("clients", clientServ.findAll());
        return "demande/form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Demande demande) {
        demandeServ.save(demande);
        return "redirect:/demande";
    }
    
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        demandeServ.findById(id).ifPresent(demande -> model.addAttribute("demande", demande));
        model.addAttribute("clients", clientServ.findAll());
        return "demande/form";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        demandeServ.delete(id);
        return "redirect:/demande";
    }
}