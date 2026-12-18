package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.AffectationBoutique;

import java.util.List;

public interface AffectationBoutiqueRepository extends JpaRepository<AffectationBoutique, Long> {
    List<AffectationBoutique> findByBoutiqueIdAndActifTrue(Long boutiqueId);
    List<AffectationBoutique> findByUtilisateurIdAndActifTrue(Long utilisateurId);
}
