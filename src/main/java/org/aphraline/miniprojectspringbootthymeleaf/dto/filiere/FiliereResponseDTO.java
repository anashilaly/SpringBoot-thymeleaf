package org.aphraline.miniprojectspringbootthymeleaf.dto.filiere;

import lombok.Getter;
import lombok.Setter;
import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Cours;

import java.util.Set;

@Getter
@Setter
public class FiliereResponseDTO {

    private Long id;
    private String code;
    private String nom;
    private Set<CoursDTO> coursDTOS;
}
