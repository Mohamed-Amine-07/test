package com.generix.legalreferential.dtov2.converter;

import com.generix.legalreferential.dtov2.enumeration.*;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ChampSiretConverter implements Converter<String, ChampSiret> {
  @Override
  public ChampSiret convert(String source) {
    return ChampSiret.fromValue(source);
  }
}
