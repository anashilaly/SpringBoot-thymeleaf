package org.aphraline.miniprojectspringbootthymeleaf.repository;

import org.aphraline.miniprojectspringbootthymeleaf.entity.DossierAdministratif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DossierAdministratifRepository extends JpaRepository<DossierAdministratif,Long> {
}
