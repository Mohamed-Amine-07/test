package com.generix.legalreferential.service.dto.custom.filter;

import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import java.io.Serializable;

public class RequestTrisDTO implements Serializable {

    private static final long serialVersionUID = -5183233724509781032L;
    private RequestTrisChamp champ;
    private RequestTrisOrdre ordre;

    public RequestTrisDTO() {}

    public RequestTrisDTO(RequestTrisChamp champ, RequestTrisOrdre ordre) {
        this.champ = champ;
        this.ordre = ordre;
    }

    public RequestTrisChamp getChamp() {
        return this.champ;
    }

    public void setChamp(RequestTrisChamp champ) {
        this.champ = champ;
    }

    public RequestTrisOrdre getOrdre() {
        return this.ordre;
    }

    public void setOrdre(RequestTrisOrdre ordre) {
        this.ordre = ordre;
    }
}
