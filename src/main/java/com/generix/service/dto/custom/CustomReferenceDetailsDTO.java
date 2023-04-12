package com.generix.service.dto.custom;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.domain.ReferenceDetails} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CustomReferenceDetailsDTO implements Serializable {

    private static final long serialVersionUID = 3L;
    private EntiteDestinataire entiteDestinataire;
    private PlateformeReception plateformeReception;
    private DonneesGestionOptionnellesB2G donneesGestionOptionnellesB2G;

    public CustomReferenceDetailsDTO() {}

    public EntiteDestinataire getEntiteDestinataire() {
        return entiteDestinataire;
    }

    public void setEntiteDestinataire(EntiteDestinataire entiteDestinataire) {
        this.entiteDestinataire = entiteDestinataire;
    }

    public PlateformeReception getPlateformeReception() {
        return plateformeReception;
    }

    public void setPlateformeReception(PlateformeReception plateformeReception) {
        this.plateformeReception = plateformeReception;
    }

    public DonneesGestionOptionnellesB2G getDonneesGestionOptionnellesB2G() {
        return donneesGestionOptionnellesB2G;
    }

    public void setDonneesGestionOptionnellesB2G(DonneesGestionOptionnellesB2G donneesGestionOptionnellesB2G) {
        this.donneesGestionOptionnellesB2G = donneesGestionOptionnellesB2G;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomReferenceDetailsDTO that = (CustomReferenceDetailsDTO) o;
        return (
            Objects.equals(entiteDestinataire, that.entiteDestinataire) &&
            Objects.equals(plateformeReception, that.plateformeReception) &&
            Objects.equals(donneesGestionOptionnellesB2G, that.donneesGestionOptionnellesB2G)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(entiteDestinataire, plateformeReception, donneesGestionOptionnellesB2G);
    }

    public CustomReferenceDetailsDTO(
        EntiteDestinataire entiteDestinataire,
        PlateformeReception plateformeReception,
        DonneesGestionOptionnellesB2G donneesGestionOptionnellesB2G
    ) {
        this.entiteDestinataire = entiteDestinataire;
        this.plateformeReception = plateformeReception;
        this.donneesGestionOptionnellesB2G = donneesGestionOptionnellesB2G;
    }
}
