package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToTypeEntiteConverter implements Converter<String, TypeEntiteDestinataire> {

    @Override
    public TypeEntiteDestinataire convert(String source) {
        try {
            return ObjectUtils.isEmpty(source) ? null : TypeEntiteDestinataire.get(source.trim().toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}
