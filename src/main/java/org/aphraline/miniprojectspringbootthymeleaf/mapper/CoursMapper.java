package org.aphraline.miniprojectspringbootthymeleaf.mapper;

import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursRequestDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Cours;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;

public class CoursMapper {

    public static Cours toEntity(CoursRequestDTO dto, Filiere filiere) {
        Cours cours = new Cours();
        cours.setCode(dto.getCode());
        cours.setIntitule(dto.getIntitule());
        cours.setFiliere(filiere);
        return cours;
    }

    public static CoursResponseDTO toResponseDTO(Cours cours) {
        CoursResponseDTO dto = new CoursResponseDTO();
        dto.setId(cours.getId());
        dto.setCode(cours.getCode());
        dto.setIntitule(cours.getIntitule());

        if (cours.getFiliere() != null) {
            dto.setFiliereId(cours.getFiliere().getId());
            dto.setFiliereCode(cours.getFiliere().getCode());
            dto.setFiliereNom(cours.getFiliere().getNom());
        }

        return dto;
    }

}
