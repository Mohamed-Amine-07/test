package com.generix.legalreferential.service.dto.custom.filter.v1;

import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import java.io.Serializable;

public class FilterRequestDTO implements Serializable {

    private static final long serialVersionUID = -8524074677599219798L;

    private FilterRequestOperator op;

    private String valeur;

    public FilterRequestDTO() {}

    public FilterRequestDTO(FilterRequestOperator op, String valeur) {
        this.op = op;
        this.valeur = valeur;
    }

    public FilterRequestOperator getOp() {
        return this.op;
    }

    public void setOp(FilterRequestOperator op) {
        this.op = op;
    }

    public String getValeur() {
        return this.valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }
}
