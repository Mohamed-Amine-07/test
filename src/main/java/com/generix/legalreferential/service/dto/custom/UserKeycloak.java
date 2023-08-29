package com.generix.legalreferential.service.dto.custom;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.util.Objects;

public class UserKeycloak implements Serializable {

    private static final long serialVersionUID = 8327298922341209956L;

    private String id;

    private String firstName;

    private String lastName;

    private String email;

    private boolean enabled;

    private String username;

    @JsonIgnore
    private UserKeycloakCredentials credentials;

    public UserKeycloak() {
        //
    }

    public UserKeycloak(String id, String firstName, String lastName, String email, boolean enabled, String username) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.enabled = enabled;
        this.username = username;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserKeycloakCredentials getCredentials() {
        return credentials;
    }

    public void setCredentials(UserKeycloakCredentials credentials) {
        this.credentials = credentials;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UserKeycloak that = (UserKeycloak) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return (
            "UserKeycloak{" +
            "id='" +
            id +
            '\'' +
            ", firstName='" +
            firstName +
            '\'' +
            ", lastName='" +
            lastName +
            '\'' +
            ", email='" +
            email +
            '\'' +
            ", enabled=" +
            enabled +
            ", username='" +
            username +
            '\'' +
            '}'
        );
    }
}
