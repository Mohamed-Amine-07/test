package com.generix.legalreferential.service.dto.custom;

import com.generix.legalreferential.domain.enumeration.Type;
import java.io.Serializable;
import java.util.Objects;

public class RoutingCodeInformation implements Serializable {

    private static final long serialVersionUID = -9060174960925930841L;
    private Long id;
    private String label;

    private Type type;

    public RoutingCodeInformation() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RoutingCodeInformation that = (RoutingCodeInformation) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "RoutingCode{" + "id=" + id + ", label='" + label + '\'' + ", type=" + type + '}';
    }
}
