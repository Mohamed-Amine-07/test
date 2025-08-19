package com.generix.legalreferential.web.rest.errors;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serial;
import java.io.Serializable;

public record FieldErrorVM(@JsonProperty("titre") String title, @JsonProperty("champ") String field, @JsonProperty("detail") String detail)
    implements Serializable {
    @Serial
    private static final long serialVersionUID = 8035626918350242458L;

    public FieldErrorVM(String title, String field, String detail) {
        this.title = title;
        this.field = field;
        this.detail = detail;
    }

    @Override
    public String toString() {
        return "FieldError{" + "title='" + title + '\'' + ", field='" + field + '\'' + ", detail='" + detail + '\'' + '}';
    }
}
