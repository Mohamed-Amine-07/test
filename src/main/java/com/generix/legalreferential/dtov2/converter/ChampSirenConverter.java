package com.generix.legalreferential.dtov2.converter;

import com.generix.legalreferential.dtov2.enumeration.ChampSiren;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ChampSirenConverter implements Converter<String, ChampSiren> {
  @Override
  public ChampSiren convert(String source) {
    return ChampSiren.fromValue(source);
  }
}
