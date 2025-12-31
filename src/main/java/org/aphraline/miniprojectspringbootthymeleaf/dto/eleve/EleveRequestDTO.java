package org.aphraline.miniprojectspringbootthymeleaf.dto.eleve;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class EleveRequestDTO {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @Email(message = "Email invalide")
    private String email;

    private String photoUrl;
    private String telephone;
    private String adresse;

    @NotNull(message = "Le sexe est obligatoire")
    private String sexe;

    private String nationalite;

    @DecimalMin(value = "0.0", message = "La note doit être positive")
    @DecimalMax(value = "20.0", message = "La note maximale est 20")
    private Double notes;

    @Past(message = "La date de naissance doit être dans le passé")
    private LocalDate dateNaissance;

    @NotNull(message = "La filière est obligatoire")
    private Long filiereId;

    private Set<Long> coursIds;
}
