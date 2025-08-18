package com.generix.legalreferential.service.dto.custom.annuaire.v1;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.service.dto.validation.NotBlankIfPresent;
import com.generix.legalreferential.service.dto.validation.v1.*;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InformationAdressageDTO implements Serializable {

  private static final long serialVersionUID = 1297957682455532574L;

  @OnlyDigitsConstraint(fieldName = "siren", length = 9)
  @NotNull(message = "siren ne doit pas être null")
  private String siren;

  @OnlyDigitsConstraint(fieldName = "siret", length = 14)
  private String siret;

  @NotBlankIfPresent(fieldName = "identifiantRoutage")
  @AlphanumericExtendedConstraint(fieldName = "identifiantRoutage", maxLength = 100)
  private String identifiantRoutage;

  @NotBlankIfPresent(fieldName = "suffixeAdressage")
  @AlphanumericExtendedConstraint(fieldName = "suffixeAdressage", maxLength = 100)
  private String suffixeAdressage;

  @MatriculePlatformConstraint
  @NotNull(message = "matriculePlateforme ne doit pas être null")
  private String matriculePlateforme;

  // Getters and Setters
  public String getSiren() {
    return siren;
  }

  public void setSiren(String siren) {
    this.siren = siren;
  }

  public String getSiret() {
    return siret;
  }

  public void setSiret(String siret) {
    this.siret = siret;
  }

  public String getIdentifiantRoutage() {
    return identifiantRoutage;
  }

  public void setIdentifiantRoutage(String identifiantRoutage) {
    this.identifiantRoutage = identifiantRoutage;
  }

  public String getSuffixeAdressage() {
    return suffixeAdressage;
  }

  public void setSuffixeAdressage(String suffixeAdressage) {
    this.suffixeAdressage = suffixeAdressage;
  }

  public String getMatriculePlateforme() {
    return matriculePlateforme;
  }

  public void setMatriculePlateforme(String matriculePlateforme) {
    this.matriculePlateforme = matriculePlateforme;
  }
}
