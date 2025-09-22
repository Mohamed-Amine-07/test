package com.generix.legalreferential.dtov2.flux14v2;

import java.io.*;
import java.time.*;
import java.util.Objects;

public class TrackingFlux14DTO implements Serializable {

  @Serial
  private static final long serialVersionUID = -3406337366173230711L;

  private Long id;
  private LocalDate horodateProduction;
  private LocalDateTime dateDebutIntegration;
  private LocalDateTime dateFinIntegration;
  private Flux14Type typeFlux;
  private TrackingFlux14Status statut;
  private Integer sirenCount = 0;
  private Integer siretCount = 0;
  private Integer codeRoutageCount = 0;
  private Integer ligneAdressageCount = 0;
  private Integer pdpCount = 0;
  private Integer totalCount = 0;
  private Integer errorsCount = 0;

  public TrackingFlux14DTO() {
  }

  public TrackingFlux14DTO withId(Long id) {
    this.id = id;
    return this;
  }

  public TrackingFlux14DTO withHorodateProduction(LocalDate horodateProduction) {
    this.horodateProduction = horodateProduction;
    return this;
  }

  public TrackingFlux14DTO withDateDebutIntegration(LocalDateTime dateDebutIntegration) {
    this.dateDebutIntegration = dateDebutIntegration;
    return this;
  }

  public TrackingFlux14DTO withDateFinIntegration(LocalDateTime dateFinIntegration) {
    this.dateFinIntegration = dateFinIntegration;
    return this;
  }

  public TrackingFlux14DTO withTypeFlux(Flux14Type typeFlux) {
    this.typeFlux = typeFlux;
    return this;
  }

  public TrackingFlux14DTO withStatut(TrackingFlux14Status statut) {
    this.statut = statut;
    return this;
  }

  public TrackingFlux14DTO withSirenCount(Integer sirenCount) {
    this.sirenCount = sirenCount;
    return this;
  }

  public TrackingFlux14DTO withSiretCount(Integer siretCount) {
    this.siretCount = siretCount;
    return this;
  }

  public TrackingFlux14DTO withCodeRoutageCount(Integer codeRoutageCount) {
    this.codeRoutageCount = codeRoutageCount;
    return this;
  }

  public TrackingFlux14DTO withLigneAdressageCount(Integer ligneAdressageCount) {
    this.ligneAdressageCount = ligneAdressageCount;
    return this;
  }

  public TrackingFlux14DTO withPdpCount(Integer pdpCount) {
    this.pdpCount = pdpCount;
    return this;
  }

  public TrackingFlux14DTO withTotalCount(Integer totalCount) {
    this.totalCount = totalCount;
    return this;
  }

  public TrackingFlux14DTO withErrorsCount(Integer errorsCount) {
    this.errorsCount = errorsCount;
    return this;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public LocalDate getHorodateProduction() {
    return horodateProduction;
  }

  public void setHorodateProduction(LocalDate horodateProduction) {
    this.horodateProduction = horodateProduction;
  }

  public LocalDateTime getDateDebutIntegration() {
    return dateDebutIntegration;
  }

  public void setDateDebutIntegration(LocalDateTime dateDebutIntegration) {
    this.dateDebutIntegration = dateDebutIntegration;
  }

  public LocalDateTime getDateFinIntegration() {
    return dateFinIntegration;
  }

  public void setDateFinIntegration(LocalDateTime dateFinIntegration) {
    this.dateFinIntegration = dateFinIntegration;
  }

  public Flux14Type getTypeFlux() {
    return typeFlux;
  }

  public void setTypeFlux(Flux14Type typeFlux) {
    this.typeFlux = typeFlux;
  }

  public TrackingFlux14Status getStatut() {
    return statut;
  }

  public void setStatut(TrackingFlux14Status statut) {
    this.statut = statut;
  }

  public Integer getSirenCount() {
    return sirenCount;
  }

  public void setSirenCount(Integer sirenCount) {
    this.sirenCount = sirenCount;
  }

  public Integer getSiretCount() {
    return siretCount;
  }

  public void setSiretCount(Integer siretCount) {
    this.siretCount = siretCount;
  }

  public Integer getCodeRoutageCount() {
    return codeRoutageCount;
  }

  public void setCodeRoutageCount(Integer codeRoutageCount) {
    this.codeRoutageCount = codeRoutageCount;
  }

  public Integer getLigneAdressageCount() {
    return ligneAdressageCount;
  }

  public void setLigneAdressageCount(Integer ligneAdressageCount) {
    this.ligneAdressageCount = ligneAdressageCount;
  }

  public Integer getPdpCount() {
    return pdpCount;
  }

  public void setPdpCount(Integer pdpCount) {
    this.pdpCount = pdpCount;
  }

  public Integer getTotalCount() {
    return totalCount;
  }

  public void setTotalCount(Integer totalCount) {
    this.totalCount = totalCount;
  }

  public Integer getErrorsCount() {
    return errorsCount;
  }

  public void setErrorsCount(Integer errorsCount) {
    this.errorsCount = errorsCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TrackingFlux14DTO that = (TrackingFlux14DTO) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return id != null ? id.hashCode() : 0;
  }
}
