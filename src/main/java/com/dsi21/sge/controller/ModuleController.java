package com.dsi21.sge.controller;

import com.dsi21.sge.model.Etudiant;
import com.dsi21.sge.model.Module;
import com.dsi21.sge.service.ModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modules")
public class ModuleController {
    @Autowired
    private ModuleService moduleService;

    @PostMapping
    public ResponseEntity<Module> ajouter(
            @RequestBody Module m) {
        return ResponseEntity.status(201)
                .body(moduleService.ajouter(m));
    }

    @GetMapping
    public ResponseEntity<List<Module>> listerTous() {
        return ResponseEntity.ok(moduleService.listerTous());
    }

    @GetMapping("/{id}/etudiants")
    public ResponseEntity<List<Etudiant>> etudiants(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                moduleService.trouverEtudiants(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(
            @PathVariable Long id) {
        moduleService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
