package com.generix.legalreferential.config;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.UUID;

public class GenericSafeDeserializer<T> extends JsonDeserializer<T> {

    private final Class<T> targetType;

    public GenericSafeDeserializer(Class<T> targetType) {
        this.targetType = targetType;
    }

    @Override
    public T deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String value = p.getValueAsString();
        if (StringUtils.isBlank(value)) return null;

        if (Enum.class.isAssignableFrom(targetType)) {
            return deserializeEnum(p, value);
        } else if (targetType == Boolean.class || targetType == boolean.class) {
            return deserializeBoolean(p, value);
        } else if (targetType == LocalDate.class) {
            return deserializeLocalDate(p, value);
        } else if (targetType == Integer.class || targetType == int.class) {
            return deserializeInteger(p, value);
        } else if (targetType == BigDecimal.class) {
            return deserializeBigDecimal(p, value);
        } else if (targetType == UUID.class) {
            return deserializeUUID(p, value);
        }

        return handleInvalidValue(p, value, "Unsupported type");
    }

    // ---------------- ENUM ----------------
    private T deserializeEnum(JsonParser p, String value) throws InvalidFormatException {
        try {
            Method fromValueMethod = targetType.getDeclaredMethod("fromValue", String.class);
            return (T) fromValueMethod.invoke(null, value);
        } catch (InvocationTargetException | IllegalArgumentException e) {
            return handleInvalidValue(p, value, Arrays.toString(targetType.getEnumConstants()));
        } catch (NoSuchMethodException | IllegalAccessException e) {
            return safeEnumValueOf(p, value);
        }
    }

    private T safeEnumValueOf(JsonParser p, String value) throws InvalidFormatException {
        try {
            @SuppressWarnings("unchecked")
            Class<? extends Enum> enumClass = (Class<? extends Enum>) targetType;
            return (T) Enum.valueOf(enumClass, value);
        } catch (IllegalArgumentException ex) {
            return handleInvalidValue(p, value, Arrays.toString(targetType.getEnumConstants()));
        }
    }

    // ---------------- BOOLEAN ----------------
    private T deserializeBoolean(JsonParser p, String value) throws InvalidFormatException {
        value = value.trim().toLowerCase();
        if (value.equals("true")) {
            return (T) Boolean.TRUE;
        } else if (value.equals("false")) {
            return (T) Boolean.FALSE;
        }
        return handleInvalidValue(p, value, "[true, false]");
    }

    // ---------------- LOCALDATE ----------------
    private T deserializeLocalDate(JsonParser p, String value) throws InvalidFormatException {
        try {
            return (T) LocalDate.parse(value, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            return handleInvalidValue(p, value, "yyyy-MM-dd");
        }
    }

    // ---------------- INTEGER ----------------
    private T deserializeInteger(JsonParser p, String value) throws InvalidFormatException {
        try {
            return (T) Integer.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return handleInvalidValue(p, value, "Integer");
        }
    }

    // ---------------- BIGDECIMAL ----------------
    private T deserializeBigDecimal(JsonParser p, String value) throws InvalidFormatException {
        try {
            return (T) new BigDecimal(value.trim());
        } catch (NumberFormatException e) {
            return handleInvalidValue(p, value, "BigDecimal");
        }
    }

    // ---------------- UUID ----------------
    private T deserializeUUID(JsonParser p, String value) throws InvalidFormatException {
        try {
            return (T) UUID.fromString(value.trim());
        } catch (IllegalArgumentException e) {
            return handleInvalidValue(p, value, "UUID");
        }
    }

    // ---------------- HELPER METHODS ----------------
    private T handleInvalidValue(JsonParser p, String value, String allowedValues) throws InvalidFormatException {
        if (Flux13ContextHolder.isFlux13()) {
            String fieldPath = buildFieldPath(p);
            String fieldName = extractFieldName(fieldPath);
            String title = fieldName.toUpperCase() + "_INVALID_FORMAT";
            String detail = String.format(
                "La valeur '%s' n'est pas valide pour le champ '%s'. Les valeurs/formats autorisés sont : %s",
                value,
                fieldPath,
                allowedValues != null ? allowedValues : "Non spécifié"
            );

            Flux13AlertException.addAlert(title, fieldPath, detail);
            return null;
        }
        throw new InvalidFormatException(p,
            "Invalid value for type " + targetType.getSimpleName(),
            value,
            targetType);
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
