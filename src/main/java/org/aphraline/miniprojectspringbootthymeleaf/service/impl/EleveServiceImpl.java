package org.aphraline.miniprojectspringbootthymeleaf.service.impl;

import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveUpdateDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.*;
import org.aphraline.miniprojectspringbootthymeleaf.exception.BusinessException;
import org.aphraline.miniprojectspringbootthymeleaf.mapper.EleveMapper;
import org.aphraline.miniprojectspringbootthymeleaf.repository.*;
import org.aphraline.miniprojectspringbootthymeleaf.service.contracts.EleveService;
import org.aphraline.miniprojectspringbootthymeleaf.utils.ImageKitService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class EleveServiceImpl implements EleveService {

    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;
    private final DossierAdministratifRepository dossierRepository;
    private final ImageKitService imageKitService;

    public EleveServiceImpl(EleveRepository eleveRepository,
                            FiliereRepository filiereRepository,
                            CoursRepository coursRepository,
                            DossierAdministratifRepository dossierRepository,
                            ImageKitService imageKitService) {
        this.eleveRepository = eleveRepository;
        this.filiereRepository = filiereRepository;
        this.coursRepository = coursRepository;
        this.dossierRepository = dossierRepository;
        this.imageKitService = imageKitService;
    }

    @Override
    public Eleve creerEleve(Eleve eleve, MultipartFile photo) {
        try {
            if (photo != null && !photo.isEmpty()) {
                String url = imageKitService.uploadImage(photo);
                eleve.setPhotoUrl(url);
            }

            if (eleve.getFiliere() == null || eleve.getFiliere().getId() == null) {
                throw new BusinessException("Filière manquante",
                        HttpStatus.BAD_REQUEST,
                        "La filière est obligatoire",
                        "ELEVE_ERR_01");
            }

            Filiere filiere = filiereRepository.findById(eleve.getFiliere().getId())
                    .orElseThrow(() -> new BusinessException(
                            "Filière introuvable",
                            HttpStatus.NOT_FOUND,
                            "Aucune filière trouvée",
                            "ELEVE_ERR_02"
                    ));

            eleve.setFiliereBidirectionnel(filiere);

            Eleve saved = eleveRepository.save(eleve);

            DossierAdministratif dossier = new DossierAdministratif();
            dossier.setEleve(saved);
            dossier.setDateCreation(LocalDate.now());
            dossier.setNumeroInscription(generateNumeroInscription(saved));

            DossierAdministratif savedDossier = dossierRepository.save(dossier);

            saved.setDossierAdministratif(savedDossier);

            return saved;

        } catch (IOException e) {
            throw new BusinessException("Erreur d'upload de photo",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Impossible de téléverser la photo",
                    "ELEVE_ERR_03");
        }
    }

    @Override
    public Eleve affecterCours(Long eleveId, Set<Long> coursIds) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new BusinessException(
                        "Élève introuvable",
                        HttpStatus.NOT_FOUND,
                        "Aucun élève trouvé",
                        "ELEVE_ERR_04"
                ));

        if (coursIds == null || coursIds.isEmpty()) {
            throw new BusinessException("Aucun cours fourni",
                    HttpStatus.BAD_REQUEST,
                    "Vous devez fournir au moins un cours",
                    "ELEVE_ERR_05");
        }

        Set<Cours> coursSet = new HashSet<>();
        for (Long coursId : coursIds) {
            Cours cours = coursRepository.findById(coursId)
                    .orElseThrow(() -> new BusinessException(
                            "Cours introuvable",
                            HttpStatus.NOT_FOUND,
                            "Cours ID " + coursId + " non trouvé",
                            "ELEVE_ERR_06"
                    ));

            if (!cours.getFiliere().getId().equals(eleve.getFiliere().getId())) {
                throw new BusinessException(
                        "Cours incompatible",
                        HttpStatus.BAD_REQUEST,
                        "Le cours " + cours.getCode() + " n'appartient pas à la filière de l'élève",
                        "ELEVE_ERR_07"
                );
            }

            coursSet.add(cours);
        }

        eleve.setCours(coursSet);
        return eleveRepository.save(eleve);
    }

    private String generateNumeroInscription(Eleve eleve) {
        return "ENSA-" + eleve.getId() + "-" + System.currentTimeMillis();
    }

    @Override
    @Transactional
    public Eleve update(Long eleveId, EleveUpdateDTO dto) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new RuntimeException("Élève introuvable"));

        EleveMapper.update(eleve, dto);

        return eleveRepository.save(eleve);
    }


    @Override
    @Transactional
    public void deleteEleve(Long eleveId) {

        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new BusinessException(
                        "Élève introuvable",
                        HttpStatus.NOT_FOUND,
                        "Aucun élève trouvé avec l'id " + eleveId,
                        "ELEVE_ERR_10"
                ));

        eleve.getCours().clear();

        eleveRepository.delete(eleve);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EleveSummaryDTO> getAllElevesSummary() {

        return eleveRepository.findAll()
                .stream()
                .map(EleveMapper::toSummaryDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EleveResponseDTO getEleveById(Long id) {

        Eleve eleve = eleveRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "Élève introuvable",
                        HttpStatus.NOT_FOUND,
                        "Aucun élève trouvé avec l'id " + id,
                        "ELEVE_ERR_08"
                ));

        return EleveMapper.toResponseDTO(eleve);
    }


}