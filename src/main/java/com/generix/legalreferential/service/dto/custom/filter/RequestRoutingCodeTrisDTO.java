package com.generix.legalreferential.service.dto.custom.filter;

import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChampRoutingCode;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisSiretChamp;

import java.io.Serializable;

public class RequestRoutingCodeTrisDTO implements Serializable {

    private static final long serialVersionUID = -5183233724509781032L;
    private RequestTrisChampRoutingCode champ;
    private RequestTrisOrdre ordre;

    public RequestRoutingCodeTrisDTO() {}

    public RequestRoutingCodeTrisDTO(RequestTrisChampRoutingCode champ, RequestTrisOrdre ordre) {
        this.champ = champ;
        this.ordre = ordre;
    }

    public RequestTrisChampRoutingCode getChamp() {
        return this.champ;
    }

    public void setChamp(RequestTrisChampRoutingCode champ) {
        this.champ = champ;
    }

    public RequestTrisOrdre getOrdre() {
        return this.ordre;
    }

    public void setOrdre(RequestTrisOrdre ordre) {
        this.ordre = ordre;
    }
}
