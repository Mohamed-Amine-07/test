package com.generix.legalreferential.service.dto.custom;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class BodyRequestAnnuaire implements Serializable {

    private static final long serialVersionUID = 2406994349979595486L;

    @JsonProperty("where")
    private String where;

    @JsonProperty("sort")
    private String sort;

    @JsonProperty("fields")
    private String fields;

    @JsonProperty(value = "limit", defaultValue = "10")
    private Integer limit = 10;

    @JsonProperty("offset")
    private Integer offset = 0;

    public BodyRequestAnnuaire() {}

    public String getWhere() {
        return where;
    }

    public void setWhere(String where) {
        this.where = where;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getFields() {
        return fields;
    }

    public void setFields(String fields) {
        this.fields = fields;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    @Override
    public String toString() {
        return (
            "BodyRequestAnnuaire{" +
            "where='" +
            where +
            '\'' +
            ", sort='" +
            sort +
            '\'' +
            ", fields='" +
            fields +
            '\'' +
            ", limit=" +
            limit +
            ", offset=" +
            offset +
            '}'
        );
    }
}
