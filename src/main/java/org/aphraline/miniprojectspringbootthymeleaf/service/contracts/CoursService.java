package org.aphraline.miniprojectspringbootthymeleaf.service.contracts;

import org.aphraline.miniprojectspringbootthymeleaf.entity.Cours;

import java.util.List;

public interface CoursService {
    Cours creerCours(Cours cours);

    Cours modifierCours(Cours cours);

    void supprimerCours(Long id);

    List<Cours> getAllCours();

    List<Cours> getCoursByFiliereId(Long filiereId);
}
