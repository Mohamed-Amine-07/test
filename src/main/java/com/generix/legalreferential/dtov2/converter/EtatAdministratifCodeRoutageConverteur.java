package com.generix.legalreferential.dtov2.converter;

import com.generix.legalreferential.dtov2.enumeration.*;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class EtatAdministratifCodeRoutageConverteur implements Converter<String, EtatAdministratifCodeRoutage> {
  @Override
  public EtatAdministratifCodeRoutage convert(String source) {
    try {
      return EtatAdministratifCodeRoutage.fromValue(source);
    } catch (InvalidFormatException e) {
      throw new IllegalArgumentException("Invalid EtatAdministratifCodeRoutage value: " + source, e);
    }
  }
}
