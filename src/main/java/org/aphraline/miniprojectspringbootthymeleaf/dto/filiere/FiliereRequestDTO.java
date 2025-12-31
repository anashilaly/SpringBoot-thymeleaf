package org.aphraline.miniprojectspringbootthymeleaf.dto.filiere;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FiliereRequestDTO {

    @NotBlank(message = "Le code de la filière est obligatoire")
    private String code;

    @NotBlank(message = "Le nom de la filière est obligatoire")
    private String nom;
}
