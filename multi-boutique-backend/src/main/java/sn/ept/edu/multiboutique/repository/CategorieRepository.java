package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.Categorie;

import java.util.List;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    List<Categorie> findByEnseigneId(Long enseigneId);
}
