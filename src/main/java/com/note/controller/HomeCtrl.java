package com.note.controller;

import com.note.model.Candidat;
import com.note.model.Matiere;
import com.note.model.Note;
import com.note.service.CandidatServ;
import com.note.service.MatiereServ;
import com.note.service.NoteServ;
import com.note.service.NoteFinalServ;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeCtrl {

    @Autowired
    private CandidatServ candidatServ;

    @Autowired
    private MatiereServ matiereServ;

    @Autowired
    private NoteServ noteServ;

    @Autowired
    private NoteFinalServ noteFinalServ;

    @GetMapping("/")
    public String index(Model model) {
        List<Candidat> candidats = candidatServ.findAll();
        List<Matiere> matieres = matiereServ.findAll();
        
        model.addAttribute("candidats", candidats);
        model.addAttribute("matieres", matieres);
        model.addAttribute("activePage", "accueil");
        
        return "index";
    }

    @PostMapping("/calculer")
    public String calculerNote(
            @RequestParam("candidatId") Long candidatId,
            @RequestParam("matiereId") Long matiereId,
            Model model) {
        
        List<Candidat> candidats = candidatServ.findAll();
        List<Matiere> matieres = matiereServ.findAll();
        
        model.addAttribute("candidats", candidats);
        model.addAttribute("matieres", matieres);
        
        Candidat candidat = candidatServ.findById(candidatId).orElse(null);
        Matiere matiere = matiereServ.findById(matiereId).orElse(null);
        
        if (candidat != null && matiere != null) {
            List<Note> notes = noteServ.getNotesByCandidatIdAndMatiereId(
                    candidatId, matiereId
            );
            
            double noteFinale = noteFinalServ.getNoteFinalByMatiere(candidatId, matiereId);
            
            model.addAttribute("notes", notes);
            model.addAttribute("noteFinale", noteFinale);
            model.addAttribute("candidatNom", candidat.getNom());
            model.addAttribute("matiereNom", matiere.getNom());
            model.addAttribute("candidatId", candidatId);
            model.addAttribute("matiereId", matiereId);
        } else {
            model.addAttribute("error", "Veuillez sélectionner tous les champs");
        }
        
        model.addAttribute("activePage", "accueil");
        return "index";
    }
}