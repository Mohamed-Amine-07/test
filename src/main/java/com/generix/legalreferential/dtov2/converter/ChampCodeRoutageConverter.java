package com.generix.legalreferential.dtov2.converter;

import com.generix.legalreferential.dtov2.enumeration.*;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ChampCodeRoutageConverter implements Converter<String, ChampCodeRoutage> {
  @Override
  public ChampCodeRoutage convert(String source) {
    return ChampCodeRoutage.fromValue(source);
  }
}
