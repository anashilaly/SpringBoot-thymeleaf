package org.aphraline.miniprojectspringbootthymeleaf.service.impl;

import org.aphraline.miniprojectspringbootthymeleaf.entity.Cours;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;
import org.aphraline.miniprojectspringbootthymeleaf.exception.BusinessException;
import org.aphraline.miniprojectspringbootthymeleaf.repository.CoursRepository;
import org.aphraline.miniprojectspringbootthymeleaf.repository.FiliereRepository;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.CoursService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;
    private final FiliereRepository filiereRepository;

    public CoursServiceImpl(CoursRepository coursRepository, FiliereRepository filiereRepository) {
        this.coursRepository = coursRepository;
        this.filiereRepository = filiereRepository;
    }

    @Override
    public Cours creerCours(Cours cours) {
        validateData(cours, false);

        Filiere filiere = filiereRepository.findById(cours.getFiliere().getId())
                .orElseThrow(() -> new BusinessException(
                        "Filière introuvable",
                        HttpStatus.NOT_FOUND,
                        "Impossible de créer un cours pour une filière inexistante",
                        "COURS_ERREUR_01"
                ));

        cours.setFiliere(filiere);
        return coursRepository.save(cours);
    }

    @Override
    public Cours modifierCours(Cours cours) {
        Cours existing = coursRepository.findById(cours.getId())
                .orElseThrow(() -> new BusinessException(
                        "Cours introuvable",
                        HttpStatus.NOT_FOUND,
                        "Impossible de modifier un cours inexistant",
                        "COURS_ERREUR_02"
                ));

        validateData(cours, true);

        existing.setCode(cours.getCode());
        existing.setIntitule(cours.getIntitule());

        if (cours.getFiliere() != null) {
            Filiere filiere = filiereRepository.findById(cours.getFiliere().getId())
                    .orElseThrow(() -> new BusinessException(
                            "Filière introuvable",
                            HttpStatus.NOT_FOUND,
                            "Impossible d'affecter ce cours à une filière inexistante",
                            "COURS_ERREUR_03"
                    ));
            existing.setFiliere(filiere);
        }

        return coursRepository.save(existing);
    }

    @Override
    public void supprimerCours(Long id) {
        Cours existing = coursRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "Cours introuvable",
                        HttpStatus.NOT_FOUND,
                        "Impossible de supprimer un cours inexistant",
                        "COURS_ERREUR_04"
                ));
        coursRepository.delete(existing);
    }



    @Override
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    @Override
    public List<Cours> getCoursByFiliereId(Long filiereId) {
        if (!filiereRepository.existsById(filiereId)) {
            throw new BusinessException(
                    "Filière introuvable",
                    HttpStatus.NOT_FOUND,
                    "Impossible de récupérer les cours d'une filière inexistante",
                    "COURS_ERREUR_06"
            );
        }
        return coursRepository.findByFiliereId(filiereId);
    }

    private void validateData(Cours cours, boolean isUpdate) {

        Optional<Cours> coursByCode = coursRepository.findByCode(cours.getCode());
        if (coursByCode.isPresent() && (!isUpdate || !coursByCode.get().getId().equals(cours.getId()))) {
            throw new BusinessException(
                    "Code de cours déjà utilisé",
                    HttpStatus.CONFLICT,
                    "Chaque cours doit avoir un code unique",
                    "COURS_ERREUR_07"
            );
        }

        Optional<Cours> coursByIntitule = coursRepository.findByIntitule(cours.getIntitule());
        if (coursByIntitule.isPresent() && (!isUpdate || !coursByIntitule.get().getId().equals(cours.getId()))) {
            throw new BusinessException(
                    "Intitulé de cours déjà utilisé",
                    HttpStatus.CONFLICT,
                    "Chaque cours doit avoir un intitulé unique",
                    "COURS_ERREUR_08"
            );
        }
    }
}
