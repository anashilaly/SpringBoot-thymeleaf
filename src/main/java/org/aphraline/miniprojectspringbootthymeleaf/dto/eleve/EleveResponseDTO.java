package org.aphraline.miniprojectspringbootthymeleaf.dto.eleve;

import lombok.Getter;
import lombok.Setter;
import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursDTO;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class EleveResponseDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String photoUrl;
    private String telephone;
    private String adresse;
    private String sexe;
    private String nationalite;
    private Double notes;
    private LocalDate dateNaissance;

    private Long filiereId;
    private String filiereCode;
    private String filiereNom;

    private Set<CoursDTO> cours;

    private String numeroInscription;
    private LocalDate dateCreationDossier;
    private String observation;
    private String status;
}
