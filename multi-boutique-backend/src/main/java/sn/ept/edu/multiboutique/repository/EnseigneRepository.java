package sn.ept.edu.multiboutique.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.multiboutique.entity.Enseigne;

import java.util.Optional;

public interface EnseigneRepository extends JpaRepository<Enseigne, Long> {
    Optional<Enseigne> findByNom(String nom);
}
