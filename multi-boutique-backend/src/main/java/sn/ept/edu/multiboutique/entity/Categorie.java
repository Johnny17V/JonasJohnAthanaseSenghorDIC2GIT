package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
        name = "categorie",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_categorie_enseigne_nom", columnNames = {"enseigne_id", "nom"})
        }
)
public class Categorie extends BaseEntity {

    @NotBlank
    @Size(max = 80)
    @Column(name = "nom", nullable = false, length = 80)
    private String nom;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", foreignKey = @ForeignKey(name = "fk_categorie_parent"))
    private Categorie parent;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enseigne_id", nullable = false, foreignKey = @ForeignKey(name = "fk_categorie_enseigne"))
    private Enseigne enseigne;
}
