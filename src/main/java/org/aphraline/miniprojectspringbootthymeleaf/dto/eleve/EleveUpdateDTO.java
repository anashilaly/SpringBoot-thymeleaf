package org.aphraline.miniprojectspringbootthymeleaf.dto.eleve;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Status;

@Getter
@Setter
public class EleveUpdateDTO {

    private String photoUrl;
    private String telephone;
    private String adresse;

    private Status status;
    private String observation;
}

