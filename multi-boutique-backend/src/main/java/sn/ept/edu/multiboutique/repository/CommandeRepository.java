package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.Commande;

import java.util.List;
import java.util.Optional;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    Optional<Commande> findByReference(String reference);
    List<Commande> findByBoutiqueId(Long boutiqueId);
    List<Commande> findByClientId(Long clientId);
}
