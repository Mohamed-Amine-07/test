package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Type;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.RoutingCode} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RoutingCodeDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String routingCode;

    @NotNull
    @Size(max = 100)
    private String label;

    @NotNull
    private Type type;

    @NotNull
    private Instant modificationDate;

    private SiretDTO fkRoutingCodeSiret;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoutingCode() {
        return routingCode;
    }

    public void setRoutingCode(String routingCode) {
        this.routingCode = routingCode;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public SiretDTO getFkRoutingCodeSiret() {
        return fkRoutingCodeSiret;
    }

    public void setFkRoutingCodeSiret(SiretDTO fkRoutingCodeSiret) {
        this.fkRoutingCodeSiret = fkRoutingCodeSiret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RoutingCodeDTO)) {
            return false;
        }

        RoutingCodeDTO routingCodeDTO = (RoutingCodeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, routingCodeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RoutingCodeDTO{" +
            "id=" + getId() +
            ", routingCode='" + getRoutingCode() + "'" +
            ", label='" + getLabel() + "'" +
            ", type='" + getType() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            ", fkRoutingCodeSiret=" + getFkRoutingCodeSiret() +
            "}";
    }
}
