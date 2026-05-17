package com.dsi21.sge.service;

import com.dsi21.sge.model.Etudiant;
import com.dsi21.sge.model.Note;
import com.dsi21.sge.repository.EtudiantRepository;
import com.dsi21.sge.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    public Note ajouterNote(Note n){
        if (n.getValeur() < 0 || n.getValeur() > 20) {
            throw new RuntimeException("La note doit être entre 0 et 20");
        }

        Note saved = noteRepository.save(n);

        mettreAJourMoyenne(n.getEtudiant().getId());

        return saved;
    }
    public String calculerMention(double moyenne) {
        if (moyenne >= 16)
            return "Excellent";
        if (moyenne >= 14)
            return "Très bien";
        if (moyenne >= 12)
            return "Bien";
        if (moyenne >= 10)
            return "Passable";
        return "Ajourné";
    }
    public List<Note> listerParEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    public List<Note> listerParModule(Long moduleId) {
        return noteRepository.findByModuleId(moduleId);
    }

    public Double calculerMoyenne(Long etudiantId) {
        return noteRepository.calculerMoyenne(etudiantId);
    }

    public void mettreAJourMoyenne(Long etudiantId) {

        Double moyenne = calculerMoyenne(etudiantId);

        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow();

        etudiant.setMoyenne(moyenne != null ? moyenne : 0);

        etudiantRepository.save(etudiant);
    }

    public Note modifier(Long id, Note note) {

        Note ancienne = noteRepository.findById(id)
                .orElseThrow();

        ancienne.setValeur(note.getValeur());

        Note updated = noteRepository.save(ancienne);

        mettreAJourMoyenne(
                ancienne.getEtudiant().getId()
        );

        return updated;
    }

    public void supprimer(Long id) {

        Note note = noteRepository.findById(id)
                .orElseThrow();

        Long etudiantId = note.getEtudiant().getId();

        noteRepository.delete(note);

        mettreAJourMoyenne(etudiantId);
    }
}
