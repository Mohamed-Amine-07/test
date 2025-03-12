package com.generix.legalreferential.service.dto.custom;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.AppStatus;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppHealthDTO {

    private static final long serialVersionUID = 4374763619463008605L;

    private AppStatus statut;
    private String message;
    private Map<String, String> messages;

    public AppHealthDTO() {}

    public AppHealthDTO(AppStatus statut, String message) {
        this.statut = statut;
        this.message = message;
    }

    public AppHealthDTO(AppStatus statut, Map<String, String> messages) {
        this.statut = statut;
        this.messages = messages;
    }

    public AppStatus getStatut() {
        return statut;
    }

    public void setStatut(AppStatus statut) {
        this.statut = statut;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Map<String, String> getMessages() {
        return messages;
    }

    public void setMessages(Map<String, String> messages) {
        this.messages = messages;
    }
}
