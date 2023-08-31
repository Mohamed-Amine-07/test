package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;

public class UserKeycloakCredentials implements Serializable {

    private static final long serialVersionUID = -5634784405528325268L;

    private String type;
    private boolean temporary;
    private String value;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isTemporary() {
        return temporary;
    }

    public void setTemporary(boolean temporary) {
        this.temporary = temporary;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
