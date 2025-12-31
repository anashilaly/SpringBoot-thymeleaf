package org.aphraline.miniprojectspringbootthymeleaf.controller;

import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereRequestDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;
import org.aphraline.miniprojectspringbootthymeleaf.mapper.FiliereMapper;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listFilieres(Model model) {
        List<FiliereSummaryDTO> filieres = filiereService.getAllFilieres().stream()
                .map(FiliereMapper::toSummaryDTO)
                .collect(Collectors.toList());
        model.addAttribute("filieres", filieres);
        model.addAttribute("filiereRequestDTO", new FiliereRequestDTO());
        return "filieres/list";
    }

    @PostMapping("/create")
    public String createFiliere(@Valid @ModelAttribute("filiereRequestDTO") FiliereRequestDTO requestDTO,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("errorMessage", "Impossible d'ajouter la filière.");
            return listFilieres(model);
        }

        try {
            Filiere filiere = FiliereMapper.toEntity(requestDTO);
            filiereService.creerFiliere(filiere);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible d'ajouter la filière.");
            return listFilieres(model);
        }

        return "redirect:/filieres";
    }

    @PostMapping("/update/{id}")
    public String updateFiliere(@PathVariable Long id,
                                @Valid @ModelAttribute("filiereRequestDTO") FiliereRequestDTO requestDTO,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("errorMessage", "Impossible de modifier la filière.");
            return listFilieres(model);
        }

        try {
            Filiere filiere = FiliereMapper.toEntity(requestDTO);
            filiere.setId(id);
            filiereService.modifierFiliere(filiere);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible de modifier la filière.");
            return listFilieres(model);
        }

        return "redirect:/filieres";
    }


    @GetMapping("/{id}")
    public String getFiliereDetails(@PathVariable Long id, Model model) {
        FiliereResponseDTO filiere = FiliereMapper.toDTO(filiereService.getFiliereById(id));
        model.addAttribute("filiere", filiere);
        return "filieres/details";
    }
}
