package com.generix.legalreferential.service.dto.custom.filter;

import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisSirenChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisSiretChamp;

import java.io.Serializable;

public class RequestSirenTrisDTO implements Serializable {

    private static final long serialVersionUID = -5183233724509781032L;
    private RequestTrisSirenChamp champ;
    private RequestTrisOrdre ordre;

    public RequestSirenTrisDTO() {}

    public RequestSirenTrisDTO(RequestTrisSirenChamp champ, RequestTrisOrdre ordre) {
        this.champ = champ;
        this.ordre = ordre;
    }

    public RequestTrisSirenChamp getChamp() {
        return champ;
    }

    public void setChamp(RequestTrisSirenChamp champ) {
        this.champ = champ;
    }

    public RequestTrisOrdre getOrdre() {
        return ordre;
    }

    public void setOrdre(RequestTrisOrdre ordre) {
        this.ordre = ordre;
    }
}
