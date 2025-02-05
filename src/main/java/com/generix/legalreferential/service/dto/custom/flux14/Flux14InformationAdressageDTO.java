package com.generix.legalreferential.service.dto.custom.flux14;

import java.io.Serializable;
import javax.validation.constraints.NotNull;

public class Flux14InformationAdressageDTO implements Serializable {

    private static final long serialVersionUID = 1297957682455532844L;

    @NotNull
    private String identifiantAdressage;

    @NotNull
    private String sirenDestinataire;

    private String siretDestinataire;
    private String identifiantRoutageDestinataire;
    private String suffixe;

    public Flux14InformationAdressageDTO() {}

    public Flux14InformationAdressageDTO(
        String identifiantAdressage,
        String sirenDestinataire,
        String siretDestinataire,
        String identifiantRoutageDestinataire,
        String suffixe
    ) {
        this.identifiantAdressage = identifiantAdressage;
        this.sirenDestinataire = sirenDestinataire;
        this.siretDestinataire = siretDestinataire;
        this.identifiantRoutageDestinataire = identifiantRoutageDestinataire;
        this.suffixe = suffixe;
    }

    public String getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public String getSirenDestinataire() {
        return sirenDestinataire;
    }

    public void setSirenDestinataire(String sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    public String getSiretDestinataire() {
        return siretDestinataire;
    }

    public void setSiretDestinataire(String siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public String getIdentifiantRoutageDestinataire() {
        return identifiantRoutageDestinataire;
    }

    public void setIdentifiantRoutageDestinataire(String identifiantRoutageDestinataire) {
        this.identifiantRoutageDestinataire = identifiantRoutageDestinataire;
    }

    public String getSuffixe() {
        return suffixe;
    }

    public void setSuffixe(String suffixe) {
        this.suffixe = suffixe;
    }
}
