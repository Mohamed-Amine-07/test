package com.generix.legalreferential.service.dto.custom.filter;

import com.generix.legalreferential.service.dto.custom.enumeration.RequestSiretReturnChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisSiretChamp;

import java.io.Serializable;

public class RequestSiretTrisDTO implements Serializable {

    private static final long serialVersionUID = -5183233724509781032L;
    private RequestTrisSiretChamp champ;
    private RequestTrisOrdre ordre;

    public RequestSiretTrisDTO() {}

    public RequestSiretTrisDTO(RequestTrisSiretChamp champ, RequestTrisOrdre ordre) {
        this.champ = champ;
        this.ordre = ordre;
    }

    public RequestTrisSiretChamp getChamp() {
        return this.champ;
    }

    public void setChamp(RequestTrisSiretChamp champ) {
        this.champ = champ;
    }

    public RequestTrisOrdre getOrdre() {
        return this.ordre;
    }

    public void setOrdre(RequestTrisOrdre ordre) {
        this.ordre = ordre;
    }
}
