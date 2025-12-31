package org.aphraline.miniprojectspringbootthymeleaf.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "dossiers_administratifs")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class DossierAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroInscription;

    @Column(nullable = false)
    private LocalDate dateCreation;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String observation;

    @OneToOne
    @JoinColumn(name = "eleve_id", nullable = false, unique = true)
    private Eleve eleve;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DossierAdministratif dossier = (DossierAdministratif) o;
        return id != null && id.equals(dossier.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}

