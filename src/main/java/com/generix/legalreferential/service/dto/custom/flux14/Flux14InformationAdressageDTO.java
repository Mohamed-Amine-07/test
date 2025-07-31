package com.generix.legalreferential.service.dto.custom.flux14;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.config.Patterns;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Flux14InformationAdressageDTO implements Serializable {

    private static final long serialVersionUID = 1297957682455532844L;

    @NotNull
    private String identifiantAdressage;

    @Pattern(regexp = Patterns.SIREN, message = "siren doit contenir exactement 9 chiffres")
    @NotNull(message = "siren ne doit pas être null")
    private String sirenDestinataire;

    @Pattern(regexp = Patterns.SIRET, message = "siret doit contenir exactement 14 chiffres")
    private String siretDestinataire;

    @Size(max = 100, message = "identifiantRoutage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = Patterns.REGEX_ALPHANUMERIC_EXTENDED,
        message = "identifiantRoutage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_)."
    )
    private String identifiantRoutageDestinataire;

    @Size(max = 100, message = "suffixeAdressage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = Patterns.REGEX_ALPHANUMERIC_EXTENDED,
        message = "suffixeAdressage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_)."
    )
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
