package org.aphraline.miniprojectspringbootthymeleaf.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "filieres")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String nom;

    @OneToMany(mappedBy = "filiere" , fetch = FetchType.LAZY)
    private Set<Eleve> eleves = new HashSet<>();

    @OneToMany(mappedBy = "filiere" , fetch = FetchType.LAZY)
    private Set<Cours> cours = new HashSet<>();



    public void addEleve(Eleve eleve) {
        eleves.add(eleve);
        eleve.setFiliere(this);
    }

    public void removeEleve(Eleve eleve) {
        eleves.remove(eleve);
        eleve.setFiliere(null);
    }

    public void addCours(Cours cours) {
        this.cours.add(cours);
        cours.setFiliere(this);
    }

    public void removeCours(Cours cours) {
        this.cours.remove(cours);
        cours.setFiliere(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Filiere filiere = (Filiere) o;
        return id != null && id.equals(filiere.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }


}
