package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.Produit;

import java.util.List;
import java.util.Optional;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    Optional<Produit> findBySku(String sku);
    List<Produit> findByEnseigneId(Long enseigneId);
}
