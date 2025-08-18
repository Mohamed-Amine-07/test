package com.generix.legalreferential.dtov2.converter;

import com.generix.legalreferential.dtov2.enumeration.AddressLineInclureFields;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class AddressLineInclureFieldsConverter implements Converter<String, AddressLineInclureFields> {

    @Override
    public AddressLineInclureFields convert(String source) {
        return AddressLineInclureFields.fromValue(source);
    }
}
