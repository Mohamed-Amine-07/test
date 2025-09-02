package com.generix.legalreferential.dtov2.response;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serial;
import java.io.Serializable;

public record FieldErrorV2(@JsonProperty("titre") String title, @JsonProperty("champ") String field, @JsonProperty("detail") String detail)
    implements Serializable {
    @Serial
    private static final long serialVersionUID = 8035626918350242458L;

    public FieldErrorV2(String title, String field, String detail) {
        this.title = title;
        this.field = field;
        this.detail = detail;
    }

    @Override
    public String toString() {
        return "FieldError{" + "title='" + title + '\'' + ", field='" + field + '\'' + ", detail='" + detail + '\'' + '}';
    }
}
