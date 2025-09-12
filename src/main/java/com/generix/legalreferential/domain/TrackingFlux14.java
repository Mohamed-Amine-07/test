package com.generix.legalreferential.domain;

import com.generix.legalreferential.dtov2.flux14v2.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * A TrackingFlux14.
 */
@Entity
@Table(name = "tracking_flux14")
public class TrackingFlux14 extends AbstractAuditingEntity<Long> {

    private static final long serialVersionUID = -5286116943769278889L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "horodate_production", nullable = false)
    private LocalDate horodateProduction;

    @NotNull
    @Column(name = "date_debut_integration", nullable = false)
    private LocalDateTime dateDebutIntegration;

    @NotNull
    @Column(name = "date_fin_integration", nullable = false)
    private LocalDateTime dateFinIntegration;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type_flux", nullable = false)
    private Flux14Type typeFlux;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false)
    private TrackingFlux14Status statut;

    @Column(name = "siren_count")
    private Integer sirenCount = 0;

    @Column(name = "siret_count")
    private Integer siretCount = 0;

    @Column(name = "code_routage_count")
    private Integer codeRoutageCount = 0;

    @Column(name = "ligne_adressage_count")
    private Integer ligneAdressageCount = 0;

    @Column(name = "pdp_count")
    private Integer pdpCount = 0;

    @Column(name = "total_count")
    private Integer totalCount = 0;

    @Column(name = "errors_count")
    private Integer errorsCount = 0;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TrackingFlux14 id(Long id) {
        this.setId(id);
        return this;
    }

    @Override
    public Long getInstanceID() {
        return this.id;
    }

    public LocalDate getHorodateProduction() {
        return horodateProduction;
    }

    public void setHorodateProduction(LocalDate horodateProduction) {
        this.horodateProduction = horodateProduction;
    }

    public TrackingFlux14 horodateProduction(LocalDate horodateProduction) {
        this.setHorodateProduction(horodateProduction);
        return this;
    }

    public LocalDateTime getDateDebutIntegration() {
        return dateDebutIntegration;
    }

    public void setDateDebutIntegration(LocalDateTime dateDebutIntegration) {
        this.dateDebutIntegration = dateDebutIntegration;
    }

    public TrackingFlux14 dateDebutIntegration(LocalDateTime dateDebutIntegration) {
        this.setDateDebutIntegration(dateDebutIntegration);
        return this;
    }

    public LocalDateTime getDateFinIntegration() {
        return dateFinIntegration;
    }

    public void setDateFinIntegration(LocalDateTime dateFinIntegration) {
        this.dateFinIntegration = dateFinIntegration;
    }

    public TrackingFlux14 dateFinIntegration(LocalDateTime dateFinIntegration) {
        this.setDateFinIntegration(dateFinIntegration);
        return this;
    }

    public Flux14Type getTypeFlux() {
        return typeFlux;
    }

    public void setTypeFlux(Flux14Type typeFlux) {
        this.typeFlux = typeFlux;
    }

    public TrackingFlux14 typeFlux(Flux14Type typeFlux) {
        this.setTypeFlux(typeFlux);
        return this;
    }

    public TrackingFlux14Status getStatut() {
        return statut;
    }

    public void setStatut(TrackingFlux14Status statut) {
        this.statut = statut;
    }

    public TrackingFlux14 statut(TrackingFlux14Status statut) {
        this.setStatut(statut);
        return this;
    }

    public Integer getSirenCount() {
        return sirenCount;
    }

    public void setSirenCount(Integer sirenCount) {
        this.sirenCount = sirenCount;
    }

    public TrackingFlux14 sirenCount(Integer sirenCount) {
        this.setSirenCount(sirenCount);
        return this;
    }

    public Integer getSiretCount() {
        return siretCount;
    }

    public void setSiretCount(Integer siretCount) {
        this.siretCount = siretCount;
    }

    public TrackingFlux14 siretCount(Integer siretCount) {
        this.setSiretCount(siretCount);
        return this;
    }

    public Integer getCodeRoutageCount() {
        return codeRoutageCount;
    }

    public void setCodeRoutageCount(Integer codeRoutageCount) {
        this.codeRoutageCount = codeRoutageCount;
    }

    public TrackingFlux14 codeRoutageCount(Integer codeRoutageCount) {
        this.setCodeRoutageCount(codeRoutageCount);
        return this;
    }

    public Integer getLigneAdressageCount() {
        return ligneAdressageCount;
    }

    public void setLigneAdressageCount(Integer ligneAdressageCount) {
        this.ligneAdressageCount = ligneAdressageCount;
    }

    public TrackingFlux14 ligneAdressageCount(Integer ligneAdressageCount) {
        this.setLigneAdressageCount(ligneAdressageCount);
        return this;
    }

    public Integer getPdpCount() {
        return pdpCount;
    }

    public void setPdpCount(Integer pdpCount) {
        this.pdpCount = pdpCount;
    }

    public TrackingFlux14 pdpCount(Integer pdpCount) {
        this.setPdpCount(pdpCount);
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public TrackingFlux14 totalCount(Integer totalCount) {
        this.setTotalCount(totalCount);
        return this;
    }

    public Integer getErrorsCount() {
        return errorsCount;
    }

    public void setErrorsCount(Integer errorsCount) {
        this.errorsCount = errorsCount;
    }

    public TrackingFlux14 errorsCount(Integer errorsCount) {
        this.setErrorsCount(errorsCount);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TrackingFlux14)) {
            return false;
        }
        return id != null && id.equals(((TrackingFlux14) o).id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return (
            "TrackingFlux14{" +
            "id=" +
            getId() +
            ", horodateProduction='" +
            getHorodateProduction() +
            "'" +
            ", dateDebutIntegration='" +
            getDateDebutIntegration() +
            "'" +
            ", dateFinIntegration='" +
            getDateFinIntegration() +
            "'" +
            ", typeFlux='" +
            getTypeFlux() +
            "'" +
            ", statut='" +
            getStatut() +
            "'" +
            ", sirenCount=" +
            getSirenCount() +
            ", siretCount=" +
            getSiretCount() +
            ", codeRoutageCount=" +
            getCodeRoutageCount() +
            ", ligneAdressageCount=" +
            getLigneAdressageCount() +
            ", pdpCount=" +
            getPdpCount() +
            ", totalCount=" +
            getTotalCount() +
            ", errorsCount=" +
            getErrorsCount() +
            "}"
        );
    }
}
