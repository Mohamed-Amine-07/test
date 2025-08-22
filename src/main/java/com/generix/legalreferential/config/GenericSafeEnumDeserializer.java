package com.generix.legalreferential.config;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class GenericSafeEnumDeserializer extends JsonDeserializer<Enum<?>> {

    private final Class<?> enumType;

    public GenericSafeEnumDeserializer(Class<?> enumType) {
        this.enumType = enumType;
    }

    @Override
    public Enum<?> deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String value = p.getValueAsString();
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            Method fromValueMethod = enumType.getDeclaredMethod("fromValue", String.class);
            return (Enum<?>) fromValueMethod.invoke(null, value);
        } catch (InvocationTargetException | IllegalArgumentException e) {
            return handleInvalidEnumValue(p, value);
        } catch (NoSuchMethodException | IllegalAccessException e) {
            return safeEnumValueOf(p, value);
        }
    }

    private Enum<?> handleInvalidEnumValue(JsonParser p, String value) throws InvalidFormatException {
        if (Flux13ContextHolder.isFlux13()) {
            String fieldPath = buildFieldPath(p);
            String fieldName = extractFieldName(fieldPath);
            String title = fieldName.toUpperCase() + "_INVALID_FORMAT";
            String allowedValues = Arrays.toString(enumType.getEnumConstants());
            String detail = String.format(
                "La valeur '%s' n'est pas valide pour le champ '%s'. Les valeurs/formats autorisés sont : %s",
                value,
                fieldPath,
                allowedValues
            );

            Flux13AlertException.addAlert(title, fieldPath, detail);
            return null;
        }
        throw new InvalidFormatException(p, "Valeur inconnu de "+enumType.getName()+":", value, enumType);
    }

    private Enum<?> safeEnumValueOf(JsonParser p, String value) throws InvalidFormatException {
        try {
            @SuppressWarnings("unchecked")
            Class<? extends Enum> enumClass = (Class<? extends Enum>) enumType;
            return Enum.valueOf(enumClass, value);
        } catch (IllegalArgumentException ex) {
            return handleInvalidEnumValue(p, value);
        }
    }

    private String extractFieldName(String fieldPath) {
        if (fieldPath.contains(".")) {
            fieldPath = fieldPath.substring(fieldPath.lastIndexOf('.') + 1);
        }
        return fieldPath.replaceAll("\\[\\d+\\]", "");
    }

    private String buildFieldPath(JsonParser p) {
        JsonStreamContext context = p.getParsingContext();
        StringBuilder sb = new StringBuilder();
        while (context != null) {
            if (context.inArray()) {
                sb.insert(0, "[" + context.getCurrentIndex() + "]");
            } else if (context.inObject() && context.getCurrentName() != null) {
                sb.insert(0, "." + context.getCurrentName());
            }
            context = context.getParent();
        }
        return !sb.isEmpty() ? sb.substring(1) : "";
    }
}

