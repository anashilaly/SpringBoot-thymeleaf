package org.aphraline.miniprojectspringbootthymeleaf.controller;

import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursRequestDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;
import org.aphraline.miniprojectspringbootthymeleaf.mapper.CoursMapper;
import org.aphraline.miniprojectspringbootthymeleaf.repository.FiliereRepository;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.CoursService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/cours")
public class CoursController {

    private final CoursService coursService;
    private final FiliereRepository filiereRepository;

    public CoursController(CoursService coursService, FiliereRepository filiereRepository) {
        this.coursService = coursService;
        this.filiereRepository = filiereRepository;
    }

    @GetMapping
    public String listCours(
            @RequestParam(value = "filiereId", required = false) Long filiereId,
            Model model
    ) {
        List<CoursResponseDTO> coursList;

        if (filiereId != null) {
            coursList = coursService.getCoursByFiliereId(filiereId)
                    .stream()
                    .map(CoursMapper::toResponseDTO)
                    .collect(Collectors.toList());
        } else {
            coursList = coursService.getAllCours()
                    .stream()
                    .map(CoursMapper::toResponseDTO)
                    .collect(Collectors.toList());
        }

        List<FiliereSummaryDTO> filieres =
                filiereRepository.findAll().stream()
                        .map(f -> new FiliereSummaryDTO(f.getId(), f.getCode(), f.getNom()))
                        .collect(Collectors.toList());

        model.addAttribute("coursList", coursList);
        model.addAttribute("filieres", filieres);
        model.addAttribute("filterFiliereId", filiereId);

        model.addAttribute("coursRequestDTO", new CoursRequestDTO());

        return "cours/list";
    }


    @PostMapping("/create")
    public String createCours(@Valid @ModelAttribute("coursRequestDTO") CoursRequestDTO requestDTO,
                              BindingResult result,
                              Model model) {

        if (result.hasErrors()) {
            model.addAttribute("errorMessage", "Impossible d'ajouter le cours.");
            return listCours(null, model);
        }

        try {
            Filiere filiere = filiereRepository.findById(requestDTO.getFiliereId())
                    .orElseThrow(() -> new RuntimeException("Filière introuvable"));

            coursService.creerCours(CoursMapper.toEntity(requestDTO, filiere));

        } catch (Exception e) {
            model.addAttribute("errorMessage", "Erreur : impossible d'ajouter le cours.");
            return listCours(null, model);
        }

        return "redirect:/cours";
    }

    @PostMapping("/update/{id}")
    public String updateCours(@PathVariable Long id,
                              @RequestParam("code") String code,
                              @RequestParam("intitule") String intitule,
                              @RequestParam("filiereId") Long filiereId,
                              Model model) {

        try {
            Filiere filiere = filiereRepository.findById(filiereId)
                    .orElseThrow(() -> new RuntimeException("Filière introuvable"));

            CoursRequestDTO dto = new CoursRequestDTO();
            dto.setCode(code);
            dto.setIntitule(intitule);
            dto.setFiliereId(filiereId);

            var cours = CoursMapper.toEntity(dto, filiere);
            cours.setId(id);

            coursService.modifierCours(cours);

        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible de modifier le cours.");
            return listCours(null, model);
        }

        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id, Model model) {

        try {
            coursService.supprimerCours(id);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible de supprimer le cours.");
            return listCours(null, model);
        }

        return "redirect:/cours";
    }


}
