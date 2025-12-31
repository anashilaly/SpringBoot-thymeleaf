package org.aphraline.miniprojectspringbootthymeleaf.repository;

import org.aphraline.miniprojectspringbootthymeleaf.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CoursRepository extends JpaRepository<Cours,Long> {

    Optional<Cours> findByCode(String code);
    Optional<Cours> findByIntitule(String intitule);
    List<Cours> findByFiliereId(Long filiereId);
}
