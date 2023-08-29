package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;

public class UserKeycloakCredentials implements Serializable {

    private static final long serialVersionUID = -5634784405528325268L;
    private String id;
    private String type;
    private String temporary;
    private String value;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTemporary() {
        return temporary;
    }

    public void setTemporary(String temporary) {
        this.temporary = temporary;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
