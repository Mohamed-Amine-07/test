package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireDonneesB2gDTO;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */

@SuppressWarnings("common-java:DuplicatedBlocks")
public class RequestFlux14RoutingCodeDTO implements Serializable {

    private static final long serialVersionUID = 5426300521794774605L;

    private Long idInstance;
    private Motif motif;

    private Statut statut;

    private String siret;

    private String identifiantRoutage;

    private String libelleCodeRoutage;

    private EstablishmentType typeEtablissement;

    private AnnuaireAdresseDTO adresse;

    private Boolean legalEngagementManagement;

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

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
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

    public EstablishmentType getTypeEtablissement() {
        return typeEtablissement;
    }

    public void setTypeEtablissement(EstablishmentType typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public Boolean getLegalEngagementManagement() {
        return legalEngagementManagement;
    }

    public void setLegalEngagementManagement(Boolean legalEngagementManagement) {
        this.legalEngagementManagement = legalEngagementManagement;
    }
}
