package com.generix.legalreferential.dtov2.converter;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.enumeration.*;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class EtatAdministratifCodeRoutageConverteur implements Converter<String, EtatAdministratifCodeRoutage> {

    @Override
    public EtatAdministratifCodeRoutage convert(String source) {
        return EtatAdministratifCodeRoutage.fromValue(source);
    }
}
