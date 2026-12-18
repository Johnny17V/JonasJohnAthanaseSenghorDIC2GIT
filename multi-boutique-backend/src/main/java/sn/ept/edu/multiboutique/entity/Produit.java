package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.ept.edu.multiboutique.entity.enums.TypeProduit;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "produit",
        indexes = {
                @Index(name = "idx_produit_titre", columnList = "titre"),
                @Index(name = "idx_produit_enseigne", columnList = "enseigne_id"),
                @Index(name = "idx_produit_type", columnList = "type_produit")
        }
)
public class Produit extends BaseEntity {

    @NotBlank
    @Size(max = 50)
    @Column(name = "sku", nullable = false, unique = true, length = 50)
    private String sku;

    @NotBlank
    @Size(max = 180)
    @Column(name = "titre", nullable = false, length = 180)
    private String titre;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @NotNull
    @DecimalMin("0.00")
    @Column(name = "prix_vente", nullable = false, precision = 12, scale = 2)
    private BigDecimal prixVente;

    @DecimalMin("0.00")
    @Column(name = "prix_location_jour", precision = 10, scale = 2)
    private BigDecimal prixLocationJour;

    @DecimalMin("0.00")
    @Column(name = "cout_remplacement", precision = 12, scale = 2)
    private BigDecimal coutRemplacement;

    @Column(name = "louable", nullable = false)
    @Builder.Default
    private Boolean louable = false;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type_produit", nullable = false, length = 30)
    private TypeProduit typeProduit;

    @Size(max = 255)
    @Column(name = "image_url", length = 255)
    private String imageUrl;

    @Column(name = "actif", nullable = false)
    @Builder.Default
    private Boolean actif = true;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enseigne_id", nullable = false, foreignKey = @ForeignKey(name = "fk_produit_enseigne"))
    private Enseigne enseigne;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "produit_categorie",
            joinColumns = @JoinColumn(name = "produit_id", foreignKey = @ForeignKey(name = "fk_prodcat_produit")),
            inverseJoinColumns = @JoinColumn(name = "categorie_id", foreignKey = @ForeignKey(name = "fk_prodcat_categorie"))
    )
    @Builder.Default
    private Set<Categorie> categories = new HashSet<>();
}
