package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */

@SuppressWarnings("common-java:DuplicatedBlocks")
public class RequestFlux14RoutingCodeDTO implements Serializable {

    private static final long serialVersionUID = 5426300521794774605L;

    private Long idInstance;
    private Motif motif;

    private StatutFlux14 statut;

    private String siret;

    private String identifiantRoutage;

    private String libelleCodeRoutage;

    private AnnuaireAdresseDTO adresse;

    private Boolean gestionEngagementJuridique;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14RoutingCodeDTO that = (RequestFlux14RoutingCodeDTO) o;
        return Objects.equals(idInstance, that.idInstance);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idInstance);
    }

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public Motif getMotif() {
        return motif;
    }

    public void setMotif(Motif motif) {
        this.motif = motif;
    }

    public StatutFlux14 getStatut() {
        return statut;
    }

    public void setStatut(StatutFlux14 statut) {
        this.statut = statut;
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

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }
}
