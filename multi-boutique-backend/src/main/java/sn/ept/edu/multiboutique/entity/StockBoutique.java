package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "stock_boutique",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_stock_boutique_produit", columnNames = {"boutique_id", "produit_id"})
        }
)
public class StockBoutique extends BaseEntity {

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_stock_boutique"))
    private Boutique boutique;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produit_id", nullable = false, foreignKey = @ForeignKey(name = "fk_stock_produit"))
    private Produit produit;

    @NotNull
    @Min(0)
    @Column(name = "quantite_disponible", nullable = false)
    @Builder.Default
    private Integer quantiteDisponible = 0;

    @NotNull
    @Min(0)
    @Column(name = "quantite_louee", nullable = false)
    @Builder.Default
    private Integer quantiteLouee = 0;

    @NotNull
    @Min(0)
    @Column(name = "seuil_alerte", nullable = false)
    @Builder.Default
    private Integer seuilAlerte = 5;
}
