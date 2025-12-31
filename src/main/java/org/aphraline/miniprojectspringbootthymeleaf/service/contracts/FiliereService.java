package org.aphraline.miniprojectspringbootthymeleaf.service.contracts;

import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;

import java.util.List;

public interface FiliereService {
    Filiere creerFiliere(Filiere filiere);

    Filiere modifierFiliere(Filiere filiere);

    Filiere getFiliereById(Long id);

    List<Filiere> getAllFilieres();
}

