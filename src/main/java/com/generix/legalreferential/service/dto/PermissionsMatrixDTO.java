package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.domain.enumeration.CheckStatus;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

public class PermissionsMatrixDTO implements Serializable {

    private static final long serialVersionUID = -2908070173822216035L;

    @NotNull
    private Long id;

    @NotNull
    private AuthoritiesConstants role;

    @NotNull
    private CheckStatus read;

    @NotNull
    private CheckStatus create;

    @NotNull
    private CheckStatus update;

    @NotNull
    private CheckStatus delete;

    @NotNull
    private CheckStatus owner;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AuthoritiesConstants getRole() {
        return role;
    }

    public void setRole(AuthoritiesConstants role) {
        this.role = role;
    }

    public CheckStatus getRead() {
        return read;
    }

    public void setRead(CheckStatus read) {
        this.read = read;
    }

    public CheckStatus getCreate() {
        return create;
    }

    public void setCreate(CheckStatus create) {
        this.create = create;
    }

    public CheckStatus getUpdate() {
        return update;
    }

    public void setUpdate(CheckStatus update) {
        this.update = update;
    }

    public CheckStatus getDelete() {
        return delete;
    }

    public void setDelete(CheckStatus delete) {
        this.delete = delete;
    }

    public CheckStatus getOwner() {
        return owner;
    }

    public void setOwner(CheckStatus owner) {
        this.owner = owner;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PermissionsMatrixDTO that = (PermissionsMatrixDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return (
            "PermissionsMatrixDTO{" +
            "id=" +
            id +
            ", role=" +
            role +
            ", read=" +
            read +
            ", create=" +
            create +
            ", update=" +
            update +
            ", delete=" +
            delete +
            ", owner=" +
            owner +
            '}'
        );
    }
}
