package com.generix.legalreferential.service.dto.custom.annuaire.v1;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.common.AnnuaireRoutingCodeDTOCommon;
import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;
import java.io.Serializable;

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
    }
)
public class AnnuaireRoutingCodeDto extends AnnuaireRoutingCodeDTOCommon implements Serializable {

    private static final long serialVersionUID = -6530840110026618592L;

    private String natureEtablissement;
    private HistorisationResponse historisation;

    public AnnuaireRoutingCodeDto() {}

    public AnnuaireRoutingCodeDto(
        String identifiantRoutage,
        String siret,
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse,
        String natureEtablissement,
        HistorisationResponse historisation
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

    @Override
    public String toString() {
        return (
            "AnnuaireRoutingCodeDto{" +
            "natureEtablissement='" +
            natureEtablissement +
            '\'' +
            ", historisation=" +
            historisation +
            "} " +
            super.toString()
        );
    }
}
