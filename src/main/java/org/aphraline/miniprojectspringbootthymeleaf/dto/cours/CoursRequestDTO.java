package org.aphraline.miniprojectspringbootthymeleaf.dto.cours;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CoursRequestDTO {

    @NotBlank(message = "Le code du cours est obligatoire")
    private String code;

    @NotBlank(message = "L'intitulé du cours est obligatoire")
    private String intitule;

    @NotNull(message = "La filière du cours est obligatoire")
    private Long filiereId;
}
