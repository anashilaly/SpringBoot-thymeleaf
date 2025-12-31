package org.aphraline.miniprojectspringbootthymeleaf.service.impl;

import org.aphraline.miniprojectspringbootthymeleaf.entity.Filiere;
import org.aphraline.miniprojectspringbootthymeleaf.exception.BusinessException;
import org.aphraline.miniprojectspringbootthymeleaf.repository.FiliereRepository;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.FiliereService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FiliereServiceImpl implements FiliereService {

    private final FiliereRepository filiereRepository;

    public FiliereServiceImpl(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    @Override
    public Filiere creerFiliere(Filiere filiere) {
        validateData(filiere, false);
        return filiereRepository.save(filiere);
    }

    @Override
    public Filiere modifierFiliere(Filiere filiere) {
        Filiere existing = filiereRepository.findById(filiere.getId())
                .orElseThrow(() -> new BusinessException(
                        "Filière introuvable",
                        HttpStatus.NOT_FOUND,
                        "Impossible de modifier une filière inexistante",
                        "FILIERE_ERREUR_01"
                ));

        validateData(filiere, true);
        existing.setCode(filiere.getCode());
        existing.setNom(filiere.getNom());

        return filiereRepository.save(existing);
    }

    @Override
    public Filiere getFiliereById(Long id) {
        return filiereRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "Filière introuvable",
                        HttpStatus.NOT_FOUND,
                        "Aucune filière trouvée pour cet ID",
                        "FILIERE_ERREUR_02"
                ));
    }

    @Override
    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    private void validateData(Filiere filiere, boolean isUpdate) {

        Optional<Filiere> filiereByCode = filiereRepository.findByCode(filiere.getCode());
        if (filiereByCode.isPresent() && (!isUpdate || !filiereByCode.get().getId().equals(filiere.getId()))) {
            throw new BusinessException(
                    "Code de filière déjà utilisé",
                    HttpStatus.CONFLICT,
                    "Chaque filière doit avoir un code unique",
                    "FILIERE_ERREUR_03"
            );
        }

        Optional<Filiere> filiereByNom = filiereRepository.findByNom(filiere.getNom());
        if (filiereByNom.isPresent() && (!isUpdate || !filiereByNom.get().getId().equals(filiere.getId()))) {
            throw new BusinessException(
                    "Nom de filière déjà utilisé",
                    HttpStatus.CONFLICT,
                    "Chaque filière doit avoir un nom unique",
                    "FILIERE_ERREUR_04"
            );
        }
    }
}
