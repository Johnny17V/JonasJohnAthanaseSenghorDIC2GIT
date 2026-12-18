package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.Boutique;

import java.util.List;
import java.util.Optional;

public interface BoutiqueRepository extends JpaRepository<Boutique, Long> {
    Optional<Boutique> findByCode(String code);
    List<Boutique> findByEnseigneId(Long enseigneId);
}
