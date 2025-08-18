package com.generix.legalreferential.service.dto.custom.request.v1;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.request.common.AnnuaireCodeRoutageUpdateRequestCommon;
import jakarta.validation.constraints.NotNull;
import java.io.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({ "typeIdentifiantRoutage", "libelleCodeRoutage", "gestionEngagementJuridique", "etatAdministratif", "adresse" })
public class AnnuaireCodeRoutageUpdateRequest extends AnnuaireCodeRoutageUpdateRequestCommon implements Serializable {

    @Serial
    private static final long serialVersionUID = 2599511412496393694L;

    @NotNull(message = "typeIdentifiantRoutage cannot be null")
    private String typeIdentifiantRoutage;

    private Boolean gestionEngagementJuridique;

    public AnnuaireCodeRoutageUpdateRequest() {}

    public AnnuaireCodeRoutageUpdateRequest(
        String libelleCodeRoutage,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse,
        String typeIdentifiantRoutage,
        Boolean gestionEngagementJuridique
    ) {
        super(libelleCodeRoutage, etatAdministratif, adresse);
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public String getTypeIdentifiantRoutage() {
        return typeIdentifiantRoutage;
    }

    public void setTypeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireCodeRoutageUpdateRequest{" +
            "typeIdentifiantRoutage='" +
            typeIdentifiantRoutage +
            '\'' +
            ", gestionEngagementJuridique=" +
            gestionEngagementJuridique +
            "} " +
            super.toString()
        );
    }
}
