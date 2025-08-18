package com.generix.legalreferential.dtov2.annuaire;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class HistorisationReadTest {

  @Test
  void testGettersSettersAndBuilder() {
    OffsetDateTime dateDefinition = OffsetDateTime.now();
    LocalDate dateDebutEffet = LocalDate.of(2023, 1, 1);

    HistorisationRead h1 = new HistorisationRead()
        .dateDefinition(dateDefinition)
        .dateDebutEffet(dateDebutEffet)
        .creePar("duponta")
        .masque(true)
        .idInstance(120);

    assertThat(h1.getDateDefinition()).isEqualTo(dateDefinition);
    assertThat(h1.getDateDebutEffet()).isEqualTo(dateDebutEffet);
    assertThat(h1.getCreePar()).isEqualTo("duponta");
    assertThat(h1.getMasque()).isTrue();
    assertThat(h1.getIdInstance()).isEqualTo(120);

    // Vérification via setters classiques
    HistorisationRead h2 = new HistorisationRead();
    h2.setDateDefinition(dateDefinition);
    h2.setDateDebutEffet(dateDebutEffet);
    h2.setCreePar("duponta");
    h2.setMasque(true);
    h2.setIdInstance(120);

    assertThat(h1).isEqualTo(h2);
    assertThat(h1.hashCode()).isEqualTo(h2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    HistorisationRead h = new HistorisationRead()
        .creePar("duponta")
        .masque(false)
        .idInstance(120);

    String toString = h.toString();
    assertThat(toString).contains("creePar");
    assertThat(toString).contains("masque");
    assertThat(toString).contains("idInstance");
  }
}
