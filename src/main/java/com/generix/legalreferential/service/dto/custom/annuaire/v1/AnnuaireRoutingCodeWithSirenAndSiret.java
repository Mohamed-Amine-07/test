package com.generix.legalreferential.service.dto.custom.annuaire.v1;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.common.AnnuaireRoutingCodeWithSirenAndSiretCommon;
import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;
import java.io.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder(
    {
        "identifiantRoutage",
        "siret",
        "typeIdentifiantRoutage",
        "libelleCodeRoutage",
        "gestionEngagementJuridique",
        "etatAdministratif",
        "natureEtablissement",
        "adresse",
        "historisation",
        "uniteLegale",
        "etablissement",
    }
)
public class AnnuaireRoutingCodeWithSirenAndSiret extends AnnuaireRoutingCodeWithSirenAndSiretCommon implements Serializable {

    @Serial
    private static final long serialVersionUID = -5444155549850338436L;

    private String natureEtablissement;
    private HistorisationResponse historisation;
    private AnnuaireSirenWithOutSirenDTO uniteLegale;
    private AnnuaireSiretWithSirenDTO etablissement;

    public AnnuaireRoutingCodeWithSirenAndSiret() {}

    public AnnuaireRoutingCodeWithSirenAndSiret(
        String identifiantRoutage,
        String siret,
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse,
        String natureEtablissement,
        HistorisationResponse historisation,
        AnnuaireSirenWithOutSirenDTO uniteLegale,
        AnnuaireSiretWithSirenDTO etablissement
    ) {
        super(
            identifiantRoutage,
            siret,
            typeIdentifiantRoutage,
            libelleCodeRoutage,
            gestionEngagementJuridique,
            etatAdministratif,
            adresse
        );
        this.natureEtablissement = natureEtablissement;
        this.historisation = historisation;
        this.uniteLegale = uniteLegale;
        this.etablissement = etablissement;
    }

    public String getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(String natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public HistorisationResponse getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationResponse historisation) {
        this.historisation = historisation;
    }

    public AnnuaireSirenWithOutSirenDTO getUniteLegale() {
        return uniteLegale;
    }

    public void setUniteLegale(AnnuaireSirenWithOutSirenDTO uniteLegale) {
        this.uniteLegale = uniteLegale;
    }

    public AnnuaireSiretWithSirenDTO getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(AnnuaireSiretWithSirenDTO etablissement) {
        this.etablissement = etablissement;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireRoutingCodeWithSirenAndSiret{" +
            "natureEtablissement='" +
            natureEtablissement +
            '\'' +
            ", historisation=" +
            historisation +
            ", uniteLegale=" +
            uniteLegale +
            ", etablissement=" +
            etablissement +
            "} " +
            super.toString()
        );
    }
}
