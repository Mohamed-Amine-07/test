package com.generix.legalreferential.dtov2.converter;

import com.generix.legalreferential.dtov2.enumeration.ChampLigneAnnuaire;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ChampLigneAnnuaireConverter implements Converter<String, ChampLigneAnnuaire> {

  @Override
  public ChampLigneAnnuaire convert(String source) {
    return ChampLigneAnnuaire.fromValue(source);
  }
}
