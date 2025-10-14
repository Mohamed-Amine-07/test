package com.generix.legalreferential.dtov2.annuaire;

public class CodeRoutageExistingInfo {
    private final Integer idInstance;
    private final String administrativeStatus; // e.g., "A" or "I"

    public CodeRoutageExistingInfo(Integer idInstance, String administrativeStatus) {
        this.idInstance = idInstance;
        this.administrativeStatus = administrativeStatus;
    }

    public Integer getIdInstance() {
        return idInstance;
    }

    public String getAdministrativeStatus() {
        return administrativeStatus;
    }
}

