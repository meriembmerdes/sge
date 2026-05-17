package com.dsi21.sge.controller;

import com.dsi21.sge.model.Note;
import com.dsi21.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {
    @Autowired
    private NoteService noteService;

    @PostMapping
    public ResponseEntity<Note> ajouter(@RequestBody Note note) {
        return ResponseEntity.ok(
                noteService.ajouterNote(note)
        );
    }

    @GetMapping("/etudiant/{id}")
    public List<Note> notesEtudiant(@PathVariable Long id) {
        return noteService.listerParEtudiant(id);
    }

    @GetMapping("/module/{id}")
    public List<Note> notesModule(@PathVariable Long id) {
        return noteService.listerParModule(id);
    }

    @GetMapping("/moyenne/{id}")
    public Double moyenne(@PathVariable Long id) {
        return noteService.calculerMoyenne(id);
    }

    @PutMapping("/{id}")
    public Note modifier(@PathVariable Long id,
                         @RequestBody Note note) {
        return noteService.modifier(id, note);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        noteService.supprimer(id);
    }
}
