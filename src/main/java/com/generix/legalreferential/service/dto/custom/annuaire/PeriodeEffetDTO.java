package com.generix.legalreferential.service.dto.custom.annuaire;

import java.io.Serializable;

public class PeriodeEffetDTO implements Serializable {
    private static final long serialVersionUID = 1570828984716527482L;
        private String dateDebutEffet;
        private String dateFinEffet;

        public String getDateDebutEffet() {
            return dateDebutEffet;
        }

        public void setDateDebutEffet(String dateDebutEffet) {
            this.dateDebutEffet = dateDebutEffet;
        }

        public String getDateFinEffet() {
            return dateFinEffet;
        }

        public void setDateFinEffet(String dateFinEffet) {
            this.dateFinEffet = dateFinEffet;
        }


}
