package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;

public class UserKeycloakRoles implements Serializable {

    private static final long serialVersionUID = 6601821945174194598L;
    private String id;

    private String name;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
