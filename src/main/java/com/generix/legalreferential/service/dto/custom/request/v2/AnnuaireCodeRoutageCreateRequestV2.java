package com.generix.legalreferential.service.dto.custom.request.v2;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.dtov2.enumeration.NatureEtablissement;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.request.common.AnnuaireCodeRoutageCreateRequestCommon;
import jakarta.validation.constraints.*;
import java.io.Serializable;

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
public class AnnuaireCodeRoutageCreateRequestV2 extends AnnuaireCodeRoutageCreateRequestCommon implements Serializable {

    private static final long serialVersionUID = 4476253398560690625L;

    @NotNull(message = "natureEtablissement ne doit pas être null")
    private NatureEtablissement natureEtablissement;

    @NotNull(message = "identifiantRoutage ne doit pas être null")
    @Size(max = 100, message = "identifiantRoutage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = Patterns.REGEX_ALPHANUMERIC_EXTENDED_V2,
        message = "identifiantRoutage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des tirets (-), des underscores (_), des barres obliques (/) et le caractère arobase (@). Les espaces ne sont pas autorisés."
    )
    private String identifiantRoutage;

    public AnnuaireCodeRoutageCreateRequestV2() {}

    public AnnuaireCodeRoutageCreateRequestV2(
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
            "AnnuaireCodeRoutageRequestV2{" +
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
