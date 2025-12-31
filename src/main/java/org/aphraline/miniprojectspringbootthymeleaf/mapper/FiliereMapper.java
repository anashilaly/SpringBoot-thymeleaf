package org.aphraline.miniprojectspringbootthymeleaf.mapper;

import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereRequestDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.filiere.FiliereSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Cours;

import java.util.Set;
import java.util.stream.Collectors;

public class FiliereMapper {

    public static Filiere toEntity(FiliereRequestDTO dto) {
        Filiere filiere = new Filiere();
        filiere.setCode(dto.getCode());
        filiere.setNom(dto.getNom());
        return filiere;
    }

    public static FiliereSummaryDTO toSummaryDTO(Filiere filiere) {
        if (filiere == null) return null;

        FiliereSummaryDTO dto = new FiliereSummaryDTO();
        dto.setId(filiere.getId());
        dto.setCode(filiere.getCode());
        dto.setNom(filiere.getNom());
        return dto;
    }

    public static FiliereResponseDTO toDTO(Filiere filiere) {
        FiliereResponseDTO dto = new FiliereResponseDTO();
        dto.setId(filiere.getId());
        dto.setCode(filiere.getCode());
        dto.setNom(filiere.getNom());

        Set<CoursDTO> coursDTOs = filiere.getCours().stream()
                .map(FiliereMapper::coursToDTO)
                .collect(Collectors.toSet());
        dto.setCoursDTOS(coursDTOs);
        return dto;
    }

    private static CoursDTO coursToDTO(Cours cours) {
        CoursDTO dto = new CoursDTO();
        dto.setId(cours.getId());
        dto.setCode(cours.getCode());
        dto.setIntitule(cours.getIntitule());
        return dto;
    }
}
