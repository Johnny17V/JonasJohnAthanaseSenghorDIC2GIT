package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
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
import sn.ept.edu.multiboutique.entity.enums.ModePaiement;
import sn.ept.edu.multiboutique.entity.enums.StatutPaiement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "paiement",
        indexes = {
                @Index(name = "idx_paiement_commande", columnList = "commande_id"),
                @Index(name = "idx_paiement_client", columnList = "client_id"),
                @Index(name = "idx_paiement_statut", columnList = "statut")
        }
)
public class Paiement extends BaseEntity {

    @NotBlank
    @Size(max = 60)
    @Column(name = "reference_transaction", nullable = false, unique = true, length = 60)
    private String referenceTransaction;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "commande_id", nullable = false, foreignKey = @ForeignKey(name = "fk_paiement_commande"))
    private Commande commande;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false, foreignKey = @ForeignKey(name = "fk_paiement_client"))
    private Utilisateur client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encaisse_par_id", foreignKey = @ForeignKey(name = "fk_paiement_employe"))
    private Utilisateur encaissePar;

    @NotNull
    @DecimalMin("0.01")
    @Column(name = "montant", nullable = false, precision = 12, scale = 2)
    private BigDecimal montant;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "mode_paiement", nullable = false, length = 25)
    private ModePaiement modePaiement;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 20)
    @Builder.Default
    private StatutPaiement statut = StatutPaiement.EN_ATTENTE;

    @NotNull
    @Column(name = "date_paiement", nullable = false)
    private LocalDateTime datePaiement;
}
