package com.generix.service.dto.custom;

import java.io.Serializable;
import java.time.Instant;

public class Periode implements Serializable {

    private Instant dateDebutValidite;

    private Instant dateFinValidite;

    public Periode() {}

    public Instant getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(Instant dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public Instant getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(Instant dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public Periode(Instant dateDebutValidite, Instant dateFinValidite) {
        this.dateDebutValidite = dateDebutValidite;
        this.dateFinValidite = dateFinValidite;
    }
}
