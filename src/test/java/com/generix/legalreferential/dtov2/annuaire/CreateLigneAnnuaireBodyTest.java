package com.generix.legalreferential.dtov2.annuaire;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CreateLigneAnnuaireBodyTest {

  @Test
  void testGettersAndSettersAndEquals() {
    CreateLigneAnnuaireBodyPeriodeEffet periodeEffet = new CreateLigneAnnuaireBodyPeriodeEffet();
    CreateLigneAnnuaireBodyInformationAdressage informationAdressage = new CreateLigneAnnuaireBodyInformationAdressage();

    CreateLigneAnnuaireBody body1 = new CreateLigneAnnuaireBody()
        .periodeEffet(periodeEffet)
        .informationAdressage(informationAdressage);

    assertEquals(periodeEffet, body1.getPeriodeEffet());
    assertEquals(informationAdressage, body1.getInformationAdressage());

    CreateLigneAnnuaireBody body2 = new CreateLigneAnnuaireBody();
    body2.setPeriodeEffet(periodeEffet);
    body2.setInformationAdressage(informationAdressage);

    assertEquals(body1, body2);
    assertEquals(body1.hashCode(), body2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    CreateLigneAnnuaireBody body = new CreateLigneAnnuaireBody()
        .periodeEffet(new CreateLigneAnnuaireBodyPeriodeEffet())
        .informationAdressage(new CreateLigneAnnuaireBodyInformationAdressage());

    String toString = body.toString();
    assertTrue(toString.contains("periodeEffet"));
    assertTrue(toString.contains("informationAdressage"));
  }
}
