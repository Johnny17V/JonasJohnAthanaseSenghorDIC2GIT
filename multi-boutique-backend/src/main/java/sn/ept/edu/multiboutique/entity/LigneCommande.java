package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "ligne_commande",
        indexes = {
                @Index(name = "idx_ligne_commande", columnList = "commande_id"),
                @Index(name = "idx_ligne_produit", columnList = "produit_id")
        }
)
public class LigneCommande extends BaseEntity {

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "commande_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ligne_commande"))
    private Commande commande;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produit_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ligne_produit"))
    private Produit produit;

    @NotNull
    @Min(1)
    @Column(name = "quantite", nullable = false)
    private Integer quantite;

    @NotNull
    @DecimalMin("0.00")
    @Column(name = "prix_unitaire", nullable = false, precision = 12, scale = 2)
    private BigDecimal prixUnitaire;

    @Min(1)
    @Column(name = "duree_location_jours")
    private Integer dureeLocationJours;

    @NotNull
    @DecimalMin("0.00")
    @Column(name = "sous_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal sousTotal;
}
