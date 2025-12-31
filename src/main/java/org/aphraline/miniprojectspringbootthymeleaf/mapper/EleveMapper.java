package org.aphraline.miniprojectspringbootthymeleaf.mapper;

import org.aphraline.miniprojectspringbootthymeleaf.dto.cours.CoursDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveUpdateDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveRequestDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Eleve;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Sexe;

import java.util.Set;
import java.util.stream.Collectors;

public class EleveMapper {

    public static Eleve toEntity(EleveRequestDTO dto) {
        Eleve eleve = new Eleve();
        eleve.setNom(dto.getNom());
        eleve.setPrenom(dto.getPrenom());
        eleve.setEmail(dto.getEmail());
        eleve.setTelephone(dto.getTelephone());
        eleve.setAdresse(dto.getAdresse());
        eleve.setSexe(dto.getSexe() != null ? Sexe.valueOf(dto.getSexe()) : null);
        eleve.setNationalite(dto.getNationalite());
        eleve.setNotes(dto.getNotes());
        eleve.setDateNaissance(dto.getDateNaissance());
        return eleve;
    }
    public static void update(Eleve eleve, EleveUpdateDTO dto) {
        if (dto.getPhotoUrl() != null) eleve.setPhotoUrl(dto.getPhotoUrl());
        if (dto.getTelephone() != null) eleve.setTelephone(dto.getTelephone());
        if (dto.getAdresse() != null) eleve.setAdresse(dto.getAdresse());

        if (eleve.getDossierAdministratif() != null) {
            if (dto.getStatus() != null) eleve.getDossierAdministratif().setStatus(dto.getStatus());
            if (dto.getObservation() != null) eleve.getDossierAdministratif().setObservation(dto.getObservation());
        }
    }

    public static EleveSummaryDTO toSummaryDTO(Eleve eleve) {

        EleveSummaryDTO dto = new EleveSummaryDTO();
        dto.setId(eleve.getId());
        dto.setNom(eleve.getNom());
        dto.setPrenom(eleve.getPrenom());
        dto.setPhotoUrl(eleve.getPhotoUrl());
        dto.setEmail(eleve.getEmail());
        dto.setSexe(eleve.getSexe());

        if (eleve.getFiliere() != null) {
            dto.setFiliereCode(eleve.getFiliere().getCode());
        }

        return dto;
    }

    public static EleveResponseDTO toResponseDTO(Eleve eleve) {

        EleveResponseDTO dto = new EleveResponseDTO();

        dto.setId(eleve.getId());
        dto.setNom(eleve.getNom());
        dto.setPrenom(eleve.getPrenom());
        dto.setEmail(eleve.getEmail());
        dto.setPhotoUrl(eleve.getPhotoUrl());
        dto.setTelephone(eleve.getTelephone());
        dto.setAdresse(eleve.getAdresse());
        dto.setSexe(eleve.getSexe() != null ? eleve.getSexe().name() : null);
        dto.setNationalite(eleve.getNationalite());
        dto.setNotes(eleve.getNotes());
        dto.setDateNaissance(eleve.getDateNaissance());

        if (eleve.getFiliere() != null) {
            dto.setFiliereId(eleve.getFiliere().getId());
            dto.setFiliereCode(eleve.getFiliere().getCode());
            dto.setFiliereNom(eleve.getFiliere().getNom());
        }

        if (eleve.getCours() != null) {
            Set<CoursDTO> coursDTOs = eleve.getCours()
                    .stream()
                    .map(cours -> {
                        CoursDTO c = new CoursDTO();
                        c.setId(cours.getId());
                        c.setCode(cours.getCode());
                        c.setIntitule(cours.getIntitule());
                        return c;
                    })
                    .collect(Collectors.toSet());

            dto.setCours(coursDTOs);
        }

        if (eleve.getDossierAdministratif() != null) {
            dto.setNumeroInscription(eleve.getDossierAdministratif().getNumeroInscription());
            dto.setDateCreationDossier(eleve.getDossierAdministratif().getDateCreation());
            dto.setObservation(eleve.getDossierAdministratif().getObservation());
            dto.setStatus(String.valueOf(eleve.getDossierAdministratif().getStatus()));
        }

        return dto;
    }

}
