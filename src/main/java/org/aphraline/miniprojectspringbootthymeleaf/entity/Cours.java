package org.aphraline.miniprojectspringbootthymeleaf.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cours")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String intitule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filiere_id", nullable = false)
    private Filiere filiere;

    @ManyToMany(mappedBy = "cours")
    private Set<Eleve> eleves = new HashSet<>();


    public void setFiliereBidirectionnel(Filiere filiere) {
        this.filiere = filiere;
        if (filiere != null && !filiere.getCours().contains(this)) {
            filiere.getCours().add(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cours cours = (Cours) o;
        return id != null && id.equals(cours.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}

