package org.aphraline.miniprojectspringbootthymeleaf.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "eleves")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Eleve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(unique = true)
    private String email;

    private String telephone;

    private String adresse;


    @Enumerated(EnumType.STRING)
    private Sexe sexe;

    private String nationalite;

    private Double notes;

    private LocalDate dateNaissance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

    @ManyToMany
    @JoinTable(
            name = "eleve_cours",
            joinColumns = @JoinColumn(name = "eleve_id"),
            inverseJoinColumns = @JoinColumn(name = "cours_id")
    )
    private Set<Cours> cours = new HashSet<>();

    @OneToOne(mappedBy = "eleve", cascade = CascadeType.ALL)
    private DossierAdministratif dossierAdministratif;


    public void setFiliereBidirectionnel(Filiere filiere) {
        this.filiere = filiere;
        if (filiere != null && !filiere.getEleves().contains(this)) {
            filiere.getEleves().add(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Eleve eleve = (Eleve) o;
        return id != null && id.equals(eleve.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}

