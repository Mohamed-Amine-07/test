package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Objects;

/**
 * EtablissementPayloadHistoUleDonneesB2gComplementaires
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("etablissementPayloadHistoUle_donneesB2gComplementaires")
public class EtablissementPayloadHistoUleDonneesB2gComplementaires {

    @JsonProperty("moa")
    private Boolean moa;

    @JsonProperty("moaUniquement")
    private Boolean moaUniquement;

    @JsonProperty("gestionStatutMiseEnPaiement")
    private Boolean gestionStatutMiseEnPaiement;

    @JsonProperty("gestionEngagementJuridique")
    private Boolean gestionEngagementJuridique;

    @JsonProperty("gestionEngagementJuridiqueOuService")
    private Boolean gestionEngagementJuridiqueOuService;

    @JsonProperty("gestionCodeService")
    private Boolean gestionCodeService;

    public EtablissementPayloadHistoUleDonneesB2gComplementaires moa(Boolean moa) {
        this.moa = moa;
        return this;
    }

    /**
     * Indique si la structure publique joue le rôle de maîtrise d’ouvrage pour les factures de travaux en plus de la réception des factures simples. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.
     * @return moa
     */

    @Schema(
        name = "moa",
        example = "true",
        description = "Indique si la structure publique joue le rôle de maîtrise d’ouvrage pour les factures de travaux en plus de la réception des factures simples. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.",
        required = false
    )
    public Boolean getMoa() {
        return moa;
    }

    public void setMoa(Boolean moa) {
        this.moa = moa;
    }

    public EtablissementPayloadHistoUleDonneesB2gComplementaires moaUniquement(Boolean moaUniquement) {
        this.moaUniquement = moaUniquement;
        return this;
    }

    /**
     * Indique si la structure publique joue uniquement le rôle de maîtrise d’ouvrage, si oui elle ne pourra recevoir que les factures de travaux. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.
     * @return moaUniquement
     */

    @Schema(
        name = "moaUniquement",
        example = "true",
        description = "Indique si la structure publique joue uniquement le rôle de maîtrise d’ouvrage, si oui elle ne pourra recevoir que les factures de travaux. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.",
        required = false
    )
    public Boolean getMoaUniquement() {
        return moaUniquement;
    }

    public void setMoaUniquement(Boolean moaUniquement) {
        this.moaUniquement = moaUniquement;
    }

    public EtablissementPayloadHistoUleDonneesB2gComplementaires gestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
        return this;
    }

    /**
     * Correspond à l’information sur la gestion du statut de mise en paiement. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.
     * @return gestionStatutMiseEnPaiement
     */

    @Schema(
        name = "gestionStatutMiseEnPaiement",
        example = "true",
        description = "Correspond à l’information sur la gestion du statut de mise en paiement. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.",
        required = false
    )
    public Boolean getGestionStatutMiseEnPaiement() {
        return gestionStatutMiseEnPaiement;
    }

    public void setGestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public EtablissementPayloadHistoUleDonneesB2gComplementaires gestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        return this;
    }

    /**
     * Indique si le numero d’engagement est obligatoire ou non.
     * @return gestionEngagementJuridique
     */

    @Schema(
        name = "gestionEngagementJuridique",
        example = "true",
        description = "Indique si le numero d’engagement est obligatoire ou non.",
        required = false
    )
    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public EtablissementPayloadHistoUleDonneesB2gComplementaires gestionEngagementJuridiqueOuService(
        Boolean gestionEngagementJuridiqueOuService
    ) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
        return this;
    }

    /**
     * Correspond à l’information sur la gestion engagement juridique ou service. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.
     * @return gestionEngagementJuridiqueOuService
     */

    @Schema(
        name = "gestionEngagementJuridiqueOuService",
        example = "true",
        description = "Correspond à l’information sur la gestion engagement juridique ou service. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.",
        required = false
    )
    public Boolean getGestionEngagementJuridiqueOuService() {
        return gestionEngagementJuridiqueOuService;
    }

    public void setGestionEngagementJuridiqueOuService(Boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public EtablissementPayloadHistoUleDonneesB2gComplementaires gestionCodeService(Boolean gestionCodeService) {
        this.gestionCodeService = gestionCodeService;
        return this;
    }

    /**
     * Correspond à l’information sur la gestion service. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.
     * @return gestionCodeService
     */

    @Schema(
        name = "gestionCodeService",
        example = "true",
        description = "Correspond à l’information sur la gestion service. Cet attribut n’est retourné que si la ligne d'annuaire est définie pour une structure publique à la maille SIREN / SIRET ou SIREN / SIRET / Code routage.",
        required = false
    )
    public Boolean getGestionCodeService() {
        return gestionCodeService;
    }

    public void setGestionCodeService(Boolean gestionCodeService) {
        this.gestionCodeService = gestionCodeService;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EtablissementPayloadHistoUleDonneesB2gComplementaires etablissementPayloadHistoUleDonneesB2gComplementaires =
            (EtablissementPayloadHistoUleDonneesB2gComplementaires) o;
        return (
            Objects.equals(this.moa, etablissementPayloadHistoUleDonneesB2gComplementaires.moa) &&
            Objects.equals(this.moaUniquement, etablissementPayloadHistoUleDonneesB2gComplementaires.moaUniquement) &&
            Objects.equals(
                this.gestionStatutMiseEnPaiement,
                etablissementPayloadHistoUleDonneesB2gComplementaires.gestionStatutMiseEnPaiement
            ) &&
            Objects.equals(
                this.gestionEngagementJuridique,
                etablissementPayloadHistoUleDonneesB2gComplementaires.gestionEngagementJuridique
            ) &&
            Objects.equals(
                this.gestionEngagementJuridiqueOuService,
                etablissementPayloadHistoUleDonneesB2gComplementaires.gestionEngagementJuridiqueOuService
            ) &&
            Objects.equals(this.gestionCodeService, etablissementPayloadHistoUleDonneesB2gComplementaires.gestionCodeService)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            moa,
            moaUniquement,
            gestionStatutMiseEnPaiement,
            gestionEngagementJuridique,
            gestionEngagementJuridiqueOuService,
            gestionCodeService
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EtablissementPayloadHistoUleDonneesB2gComplementaires {\n");
        sb.append("    moa: ").append(toIndentedString(moa)).append("\n");
        sb.append("    moaUniquement: ").append(toIndentedString(moaUniquement)).append("\n");
        sb.append("    gestionStatutMiseEnPaiement: ").append(toIndentedString(gestionStatutMiseEnPaiement)).append("\n");
        sb.append("    gestionEngagementJuridique: ").append(toIndentedString(gestionEngagementJuridique)).append("\n");
        sb.append("    gestionEngagementJuridiqueOuService: ").append(toIndentedString(gestionEngagementJuridiqueOuService)).append("\n");
        sb.append("    gestionCodeService: ").append(toIndentedString(gestionCodeService)).append("\n");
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
