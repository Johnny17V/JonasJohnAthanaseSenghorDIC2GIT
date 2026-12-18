package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.StockBoutique;

import java.util.List;
import java.util.Optional;

public interface StockBoutiqueRepository extends JpaRepository<StockBoutique, Long> {
    Optional<StockBoutique> findByBoutiqueIdAndProduitId(Long boutiqueId, Long produitId);
    List<StockBoutique> findByBoutiqueId(Long boutiqueId);
}
