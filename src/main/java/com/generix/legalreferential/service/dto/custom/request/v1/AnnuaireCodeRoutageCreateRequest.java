package com.generix.legalreferential.service.dto.custom.request.v1;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.request.common.AnnuaireCodeRoutageCreateRequestCommon;
import jakarta.validation.constraints.*;
import java.io.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder(
    {
        "natureEtablissement",
        "identifiantRoutage",
        "siret",
        "typeIdentifiantRoutage",
        "libelleCodeRoutage",
        "gestionEngagementJuridique",
        "etatAdministratif",
        "adresse",
    }
)
public class AnnuaireCodeRoutageCreateRequest extends AnnuaireCodeRoutageCreateRequestCommon implements Serializable {

    @Serial
    private static final long serialVersionUID = 4240029952710935602L;

    @NotNull(message = "natureEtablissement ne doit pas être null")
    private NatureEtablissement natureEtablissement;

    @NotNull(message = "identifiantRoutage ne doit pas être null")
    @Size(max = 100, message = "identifiantRoutage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = "^[0-9A-Za-z \\-_]+$",
        message = "identifiantRoutage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_)."
    )
    private String identifiantRoutage;

    public AnnuaireCodeRoutageCreateRequest() {}

    public AnnuaireCodeRoutageCreateRequest(
        String siret,
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse,
        NatureEtablissement natureEtablissement,
        String identifiantRoutage
    ) {
        super(siret, typeIdentifiantRoutage, libelleCodeRoutage, gestionEngagementJuridique, etatAdministratif, adresse);
        this.natureEtablissement = natureEtablissement;
        this.identifiantRoutage = identifiantRoutage;
    }

    public NatureEtablissement getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(NatureEtablissement natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireCodeRoutageRequest{" +
            "natureEtablissement=" +
            natureEtablissement +
            ", identifiantRoutage='" +
            identifiantRoutage +
            '\'' +
            "} " +
            super.toString()
        );
    }
}
