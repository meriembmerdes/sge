package com.dsi21.sge.controller;

import com.dsi21.sge.dto.BulletinDTO;
import com.dsi21.sge.model.Etudiant;
import com.dsi21.sge.repository.EtudiantRepository;
import com.dsi21.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bulletins")
public class BulletinController {
    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private NoteService noteService;

    @GetMapping
    public String liste(Model model) {

        List<Etudiant> etudiants = etudiantRepository.findAll();

        List<BulletinDTO> bulletins = new ArrayList<>();

        for (Etudiant e : etudiants) {

            double moyenne = noteService.calculerMoyenne(e.getId());

            BulletinDTO dto = new BulletinDTO(
                    e,
                    noteService.listerParEtudiant(e.getId()),
                    moyenne,
                    noteService.calculerMention(moyenne),
                    moyenne >= 10
            );

            bulletins.add(dto);
        }

        model.addAttribute("bulletins", bulletins);

        return "bulletins/liste";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id,
                         Model model) {

        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow();

        double moyenne = noteService.calculerMoyenne(id);

        BulletinDTO dto = new BulletinDTO(
                e,
                noteService.listerParEtudiant(id),
                moyenne,
                noteService.calculerMention(moyenne),
                moyenne >= 10
        );

        model.addAttribute("bulletin", dto);

        return "bulletins/detail";
    }
}
