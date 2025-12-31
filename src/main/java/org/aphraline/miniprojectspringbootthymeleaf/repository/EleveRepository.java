package org.aphraline.miniprojectspringbootthymeleaf.repository;

import org.aphraline.miniprojectspringbootthymeleaf.entity.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EleveRepository extends JpaRepository<Eleve,Long> {

    List<Eleve> findByFiliereId(Long filiereId);
}
