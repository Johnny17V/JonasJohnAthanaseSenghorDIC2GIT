package sn.ept.edu.multiboutique.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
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
@Table(name = "adresse")
public class Adresse extends BaseEntity {

    @NotBlank
    @Size(max = 150)
    @Column(name = "rue", nullable = false, length = 150)
    private String rue;

    @Size(max = 100)
    @Column(name = "complement", length = 100)
    private String complement;

    @Size(max = 80)
    @Column(name = "quartier", length = 80)
    private String quartier;

    @Size(max = 20)
    @Column(name = "code_postal", length = 20)
    private String codePostal;

    @NotBlank
    @Size(max = 80)
    @Column(name = "ville", nullable = false, length = 80)
    private String ville;

    @NotBlank
    @Size(max = 80)
    @Column(name = "pays", nullable = false, length = 80)
    private String pays;

    @Size(max = 30)
    @Column(name = "telephone", length = 30)
    private String telephone;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;
}
