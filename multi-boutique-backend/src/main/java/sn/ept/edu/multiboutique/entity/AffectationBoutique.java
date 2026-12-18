package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.ept.edu.multiboutique.entity.enums.PosteBoutique;

import java.time.LocalDate;

/**
 * Table d'association entre Utilisateur (employe/manager) et Boutique.
 * Supprime la dependance circulaire store <-> staff du modele historique.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "affectation_boutique",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_affectation_user_boutique_debut",
                        columnNames = {"utilisateur_id", "boutique_id", "date_debut"}
                )
        }
)
public class AffectationBoutique extends BaseEntity {

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "utilisateur_id", nullable = false, foreignKey = @ForeignKey(name = "fk_affectation_utilisateur"))
    private Utilisateur utilisateur;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_affectation_boutique"))
    private Boutique boutique;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "poste", nullable = false, length = 30)
    private PosteBoutique poste;

    @NotNull
    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "actif", nullable = false)
    @Builder.Default
    private Boolean actif = true;
}
