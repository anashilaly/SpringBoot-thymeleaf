package org.aphraline.miniprojectspringbootthymeleaf.dto.cours;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CoursResponseDTO {

    private Long id;
    private String code;
    private String intitule;

    private Long filiereId;
    private String filiereCode;
    private String filiereNom;
}
