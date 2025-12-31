package org.aphraline.miniprojectspringbootthymeleaf.service.contracts;

import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveResponseDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveSummaryDTO;
import org.aphraline.miniprojectspringbootthymeleaf.dto.eleve.EleveUpdateDTO;
import org.aphraline.miniprojectspringbootthymeleaf.entity.Eleve;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Set;

public interface EleveService {

    Eleve creerEleve(Eleve eleve, MultipartFile photo);

    Eleve affecterCours(Long eleveId, Set<Long> coursIds);

    Eleve update(Long eleveId, EleveUpdateDTO dto);

    void deleteEleve(Long eleveId);

    List<EleveSummaryDTO> getAllElevesSummary();

    EleveResponseDTO getEleveById(Long id);



}
