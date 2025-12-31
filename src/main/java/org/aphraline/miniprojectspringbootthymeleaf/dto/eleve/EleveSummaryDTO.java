package org.aphraline.miniprojectspringbootthymeleaf.dto.eleve;


import lombok.Getter;
import lombok.Setter;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Sexe;

@Getter
@Setter
public class EleveSummaryDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String photoUrl;
    private String email;
    private String filiereCode;
    private Sexe sexe;

}

