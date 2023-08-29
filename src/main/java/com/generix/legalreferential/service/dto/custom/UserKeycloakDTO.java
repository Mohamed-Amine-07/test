package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;
import java.util.List;

public class UserKeycloakDTO extends UserKeycloak implements Serializable {

    private static final long serialVersionUID = 8959345949155153347L;
    private List<UserKeycloakRoles> roles;

    public UserKeycloakDTO() {
        super();
    }

    public UserKeycloakDTO(UserKeycloak userKeycloak) {
        super(
            userKeycloak.getId(),
            userKeycloak.getFirstName(),
            userKeycloak.getLastName(),
            userKeycloak.getEmail(),
            userKeycloak.isEnabled(),
            userKeycloak.getUsername()
        );
    }

    public List<UserKeycloakRoles> getRoles() {
        return roles;
    }

    public void setRoles(List<UserKeycloakRoles> roles) {
        this.roles = roles;
    }

    @Override
    public String toString() {
        return "UserKeycloakDTO{" + "roles=" + roles + '}';
    }
}
