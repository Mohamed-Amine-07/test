package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * LigneAnnuairePayloadHisto
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("ligneAnnuairePayloadHisto")
public class LigneAnnuairePayloadHisto {

    @JsonProperty("matriculePlateforme")
    private String matriculePlateforme;

    @JsonProperty("identifiantRoutage")
    private String identifiantRoutage;

    @JsonProperty("identifiantAdressage")
    private String identifiantAdressage;

    @JsonProperty("siren")
    private String siren;

    @JsonProperty("siret")
    private String siret;

    @JsonProperty("suffixeAdressage")
    private String suffixeAdressage;

    @JsonProperty("dateFinEffet")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private JsonNullable<LocalDate> dateFinEffet = JsonNullable.undefined();

    @JsonProperty("dateFinEffective")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateFinEffective;

    @JsonProperty("historisation")
    private HistorisationRead historisation;

    public LigneAnnuairePayloadHisto matriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
        return this;
    }

    /**
     * Correspond à l’immatriculation / matricule de la plateforme.
     * @return matriculePlateforme
     */
    @Pattern(regexp = "^\\d{4}$")
    @Size(max = 4)
    @Schema(
        name = "matriculePlateforme",
        example = "0145",
        description = "Correspond à l’immatriculation / matricule de la plateforme.",
        required = false
    )
    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public LigneAnnuairePayloadHisto identifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
        return this;
    }

    /**
     * Correspond à l'identifiant routage d'un code-routage.
     * @return identifiantRoutage
     */
    @Pattern(regexp = "^(?!\\s+$)[-_/@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "identifiantRoutage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant routage d'un code-routage.",
        required = false
    )
    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public LigneAnnuairePayloadHisto identifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
        return this;
    }

    /**
     * Correspond à l'identifiant adressage de la ligne d'annuaire.
     * @return identifiantAdressage
     */
    @Size(max = 125)
    @Schema(
        name = "identifiantAdressage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant adressage de la ligne d'annuaire.",
        required = false
    )
    public String getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public LigneAnnuairePayloadHisto siren(String siren) {
        this.siren = siren;
        return this;
    }

    /**
     * Correspond au numéro SIREN.
     * @return siren
     */
    @Pattern(regexp = "^\\d{9}$")
    @Size(max = 9)
    @Schema(name = "siren", example = "702042755", description = "Correspond au numéro SIREN.", required = false)
    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public LigneAnnuairePayloadHisto siret(String siret) {
        this.siret = siret;
        return this;
    }

    /**
     * Correspond au numéro SIRET.
     * @return siret
     */
    @Pattern(regexp = "^\\d{14}$")
    @Size(max = 14)
    @Schema(name = "siret", example = "70204275500240", description = "Correspond au numéro SIRET.", required = false)
    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public LigneAnnuairePayloadHisto suffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
        return this;
    }

    /**
     * Correspond au suffixe de la ligne d’annuaire qui définit une maille d'adressage non rattachée à un établissement
     * @return suffixeAdressage
     */
    @Pattern(regexp = "^(?!\\s+$)[-_.@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "suffixeAdressage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond au suffixe de la ligne d’annuaire qui définit une maille d'adressage non rattachée à un établissement",
        required = false
    )
    public String getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public LigneAnnuairePayloadHisto dateFinEffet(LocalDate dateFinEffet) {
        this.dateFinEffet = JsonNullable.of(dateFinEffet);
        return this;
    }

    /**
     * Correspond à la date de fin d'effet de la ligne d’annuaire.
     * @return dateFinEffet
     */
    @Valid
    @Schema(
        name = "dateFinEffet",
        example = "2027-07-20",
        description = "Correspond à la date de fin d'effet de la ligne d’annuaire.",
        required = false
    )
    public JsonNullable<LocalDate> getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(JsonNullable<LocalDate> dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public LigneAnnuairePayloadHisto dateFinEffective(LocalDate dateFinEffective) {
        this.dateFinEffective = dateFinEffective;
        return this;
    }

    /**
     * Correspond à la date de fin effective
     * @return dateFinEffective
     */
    @Valid
    @Schema(name = "dateFinEffective", description = "Correspond à la date de fin effective", required = false)
    public LocalDate getDateFinEffective() {
        return dateFinEffective;
    }

    public void setDateFinEffective(LocalDate dateFinEffective) {
        this.dateFinEffective = dateFinEffective;
    }

    public LigneAnnuairePayloadHisto historisation(HistorisationRead historisation) {
        this.historisation = historisation;
        return this;
    }

    /**
     * Get historisation
     * @return historisation
     */
    @Valid
    @Schema(name = "historisation", required = false)
    public HistorisationRead getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationRead historisation) {
        this.historisation = historisation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LigneAnnuairePayloadHisto ligneAnnuairePayloadHisto = (LigneAnnuairePayloadHisto) o;
        return (
            Objects.equals(this.matriculePlateforme, ligneAnnuairePayloadHisto.matriculePlateforme) &&
            Objects.equals(this.identifiantRoutage, ligneAnnuairePayloadHisto.identifiantRoutage) &&
            Objects.equals(this.identifiantAdressage, ligneAnnuairePayloadHisto.identifiantAdressage) &&
            Objects.equals(this.siren, ligneAnnuairePayloadHisto.siren) &&
            Objects.equals(this.siret, ligneAnnuairePayloadHisto.siret) &&
            Objects.equals(this.suffixeAdressage, ligneAnnuairePayloadHisto.suffixeAdressage) &&
            Objects.equals(this.dateFinEffet, ligneAnnuairePayloadHisto.dateFinEffet) &&
            Objects.equals(this.dateFinEffective, ligneAnnuairePayloadHisto.dateFinEffective) &&
            Objects.equals(this.historisation, ligneAnnuairePayloadHisto.historisation)
        );
    }

    private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
        return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            matriculePlateforme,
            identifiantRoutage,
            identifiantAdressage,
            siren,
            siret,
            suffixeAdressage,
            dateFinEffet,
            dateFinEffective,
            historisation
        );
    }

    private static <T> int hashCodeNullable(JsonNullable<T> a) {
        if (a == null) {
            return 1;
        }
        return a.isPresent() ? Arrays.deepHashCode(new Object[] { a.get() }) : 31;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LigneAnnuairePayloadHisto {\n");
        sb.append("    matriculePlateforme: ").append(toIndentedString(matriculePlateforme)).append("\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
        sb.append("    identifiantAdressage: ").append(toIndentedString(identifiantAdressage)).append("\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    suffixeAdressage: ").append(toIndentedString(suffixeAdressage)).append("\n");
        sb.append("    dateFinEffet: ").append(toIndentedString(dateFinEffet)).append("\n");
        sb.append("    dateFinEffective: ").append(toIndentedString(dateFinEffective)).append("\n");
        sb.append("    historisation: ").append(toIndentedString(historisation)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
