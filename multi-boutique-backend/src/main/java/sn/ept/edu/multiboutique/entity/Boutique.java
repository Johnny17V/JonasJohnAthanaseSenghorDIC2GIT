package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.ept.edu.multiboutique.entity.enums.TypeBoutique;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "boutique",
        indexes = {
                @Index(name = "idx_boutique_enseigne", columnList = "enseigne_id"),
                @Index(name = "idx_boutique_type", columnList = "type_boutique")
        }
)
public class Boutique extends BaseEntity {

    @NotBlank
    @Size(max = 30)
    @Column(name = "code", nullable = false, unique = true, length = 30)
    private String code;

    @NotBlank
    @Size(max = 120)
    @Column(name = "nom", nullable = false, length = 120)
    private String nom;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type_boutique", nullable = false, length = 30)
    private TypeBoutique typeBoutique;

    @Email
    @Size(max = 120)
    @Column(name = "email", length = 120)
    private String email;

    @Size(max = 30)
    @Column(name = "telephone", length = 30)
    private String telephone;

    @Column(name = "active", nullable = false)
    @Builder.Default
    private Boolean active = true;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enseigne_id", nullable = false, foreignKey = @ForeignKey(name = "fk_boutique_enseigne"))
    private Enseigne enseigne;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "adresse_id", unique = true, foreignKey = @ForeignKey(name = "fk_boutique_adresse"))
    private Adresse adresse;
}
