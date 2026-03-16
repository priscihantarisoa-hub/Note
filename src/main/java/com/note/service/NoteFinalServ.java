package com.note.service;

import com.note.model.Matiere;
import com.note.model.Note;
import com.note.model.NoteFinal;
import com.note.model.parametre.Parametre;
import com.note.model.parametre.Resolution;
import com.note.repository.NoteFinalRepo;
import com.note.repository.NoteRepo;
import com.note.repository.parametre.ParametreRepo;
import com.note.service.parametre.ParametreServ;

// import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;

@Service
public class NoteFinalServ {

    @Autowired
    private NoteFinalRepo noteFinalRepo;

    @Autowired
    private ParametreRepo parametreRepo;

    @Autowired
    private ParametreServ parametreServ;

    @Autowired
    private NoteServ noteServ;

    public double getNoteFinalByMatiere(Long candidatId, Long matiereId) {
        List<Parametre> parametres = parametreRepo.findByMatiereId(matiereId);
        List<Note> notes = noteServ.getNotesByCandidatIdAndMatiereId(candidatId, matiereId);
        double sumDiff = noteServ.getSumDiffsNotes(notes);

        // Nouvelle logique : trouver le parametre dont le seuil est le plus proche de sumDiff
        Parametre closestParametre = null;
        double minDistance = Double.MAX_VALUE;

        for (Parametre parametre : parametres) {
            // Calculer la distance entre sumDiff et le seuil
            double distance = Math.abs(sumDiff - parametre.getSeuilSumDiff());
            
            // Si la distance est plus petite, on prend ce parametre
            if (distance < minDistance) {
                minDistance = distance;
                closestParametre = parametre;
            }
            // Si la distance est la meme, on prend celui avec la plus petite resolution
            else if (distance == minDistance) {
                // Comparer les resolutions (prendre le plus petit)
                if (closestParametre != null && parametre.getResolution().getId() < closestParametre.getResolution().getId()) {
                    closestParametre = parametre;
                }
            }
        }

        // Si on a trouve un parametre closest, utiliser sa resolution
        if (closestParametre != null) {
            return getNoteByResolution(closestParametre.getResolution(), notes);
        }
        return 0;
    }

    private double getNoteByResolution(Resolution resolution, List<Note> notes) {
        double note = 0;
        if (resolution.getResolution().equals("plus petit")) {
            note = getNotePlusPetit(notes);
        } else if (resolution.getResolution().equals("moyenne")) {
            note = getNoteMoyenne(notes);
        } else if (resolution.getResolution().equals("plus grand")) {
            note = getNotePlusGrand(notes);
        } else {
            note = getNoteMoyenne(notes); 
        }
        return note;
    }


    private Double getNotePlusPetit (List<Note> notes) {
        notes = noteServ.sortNotesReversed(notes);
        return notes.get(notes.size() - 1).getNote();
    }

    private Double getNoteMoyenne(List<Note> notes) {
        if (notes == null || notes.isEmpty()) { return 0.0; }
        double somme = 0.0;
        for (Note note : notes) {
            somme += note.getNote();
        }
        return somme / notes.size();
    }

    private Double getNotePlusGrand(List<Note> notes) {
        List<Note> sortedNotes = noteServ.sortNotesReversed(notes);
        return sortedNotes.get(0).getNote();
    }

    
    ////// CRUD

    public List<NoteFinal> findAll() {
        return noteFinalRepo.findAll();
    }

    public NoteFinal save(NoteFinal noteFinal) {
        return noteFinalRepo.save(noteFinal);
    }

    public Optional<NoteFinal> findById(Long id) {
        return noteFinalRepo.findById(id);
    }

    public NoteFinal update(Long id, NoteFinal noteFinalDetails) {
        Optional<NoteFinal> noteFinalOpt = noteFinalRepo.findById(id);
        if (noteFinalOpt.isPresent()) {
            NoteFinal noteFinal = noteFinalOpt.get();
            noteFinal.setNote(noteFinalDetails.getNote());
            noteFinal.setCandidat(noteFinalDetails.getCandidat());
            noteFinal.setMatiere(noteFinalDetails.getMatiere());
            return noteFinalRepo.save(noteFinal);
        }
        return null;
    }

    public void delete(Long id) {
        noteFinalRepo.deleteById(id);
    }

    public NoteFinal getNoteFinal(Long candidatId, Long matiereId) {
        return noteFinalRepo.findByCandidatIdAndMatiereId(candidatId, matiereId);
    }

    public NoteFinal saveOrUpdateNoteFinal(NoteFinal noteFinal) {
        NoteFinal existingNoteFinal = noteFinalRepo.findByCandidatIdAndMatiereId(
            noteFinal.getCandidat().getId(), 
            noteFinal.getMatiere().getId()
        );
        
        if (existingNoteFinal != null) {
            existingNoteFinal.setNote(noteFinal.getNote());
            return noteFinalRepo.save(existingNoteFinal);
        } else {
            return noteFinalRepo.save(noteFinal);
        }
    }
}
