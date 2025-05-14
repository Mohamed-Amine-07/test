package com.generix.legalreferential.domain;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.domain.enumeration.CheckStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "permissions_matrix")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class PermissionsMatrix implements Serializable {

    private static final long serialVersionUID = -4303225800278549949L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGeneratorPermissionsMatrix")
    @SequenceGenerator(name = "sequenceGeneratorPermissionsMatrix")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private AuthoritiesConstants role;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "read", nullable = false)
    private CheckStatus read;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "create", nullable = false)
    private CheckStatus create;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "update", nullable = false)
    private CheckStatus update;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "delete", nullable = false)
    private CheckStatus delete;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "owner", nullable = false)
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
        PermissionsMatrix that = (PermissionsMatrix) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return (
            "PermissionsMatrix{" +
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
