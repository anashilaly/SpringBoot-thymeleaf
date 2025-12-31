package org.aphraline.miniprojectspringbootthymeleaf.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveRequestDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveUpdateDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Eleve;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;
import org.aphraline.miniprojectspringbootthymeleaf.mapper.EleveMapper;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.CoursService;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.EleveService;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    private final EleveService eleveService;
    private final FiliereService filiereService;
    private final CoursService coursService;

    public EleveController(EleveService eleveService,
                           FiliereService filiereService,
                           CoursService coursService,
                           ObjectMapper objectMapper) {
        this.eleveService = eleveService;
        this.filiereService = filiereService;
        this.coursService = coursService;
    }

    @GetMapping
    public String listEleves(Model model) {
        try {
            List<EleveSummaryDTO> eleves = eleveService.getAllElevesSummary();

            model.addAttribute("eleves", eleves);
            model.addAttribute("filieres", filiereService.getAllFilieres());
            model.addAttribute("coursList", coursService.getAllCours());
            model.addAttribute("eleveRequestDTO", new EleveRequestDTO());
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible de charger la liste des élèves.");
        }
        return "eleves/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        try {
            EleveResponseDTO eleve = eleveService.getEleveById(id);

            Set<Long> coursIdsAffectes = eleve.getCours().stream()
                    .map(c -> c.getId())
                    .collect(Collectors.toSet());

            model.addAttribute("eleve", eleve);
            model.addAttribute("coursList", coursService.getAllCours());
            model.addAttribute("coursIdsAffectes", coursIdsAffectes);

        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible de charger les détails de l'élève.");
        }

        return "eleves/details";
    }

    @PostMapping("/create")
    public String createEleve(
            @Valid @ModelAttribute("eleveRequestDTO") EleveRequestDTO dto,
            BindingResult result,
            @RequestParam(value = "photo", required = false) MultipartFile photo,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return listEleves(model);
        }

        try {
            Eleve eleve = EleveMapper.toEntity(dto);

            Filiere f = new Filiere();
            f.setId(dto.getFiliereId());
            eleve.setFiliere(f);

            eleveService.creerEleve(eleve, photo);

            if (dto.getCoursIds() != null) {
                eleveService.affecterCours(eleve.getId(), dto.getCoursIds());
            }

            return "redirect:/eleves";

        } catch (Exception e) {
            model.addAttribute("errorMessage", "Impossible d'ajouter un élève.");
            return listEleves(model);
        }
    }

    @PostMapping("/update/{id}")
    public String updateEleve(@PathVariable Long id,
                              EleveUpdateDTO dto,
                              RedirectAttributes redirectAttributes) {

        try {
            eleveService.update(id, dto);
            return "redirect:/eleves/" + id;

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Impossible de modifier l'élève.");
            return "redirect:/eleves/" + id;
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id,
                              RedirectAttributes redirectAttributes) {

        try {
            eleveService.deleteEleve(id);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Impossible de supprimer l'élève.");
        }

        return "redirect:/eleves";
    }

    @PostMapping("/{id}/cours")
    public String affecterCours(
            @PathVariable Long id,
            @RequestParam(value = "coursIds", required = false) Set<Long> coursIds,
            RedirectAttributes redirectAttributes) {

        try {
            if (coursIds == null) {
                coursIds = Set.of();
            }

            eleveService.affecterCours(id, coursIds);

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Impossible de mettre à jour les cours.");
        }

        return "redirect:/eleves/" + id;
    }
}
