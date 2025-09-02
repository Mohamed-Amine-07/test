package com.generix.legalreferential.config;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class GenericSafeDeserializerModule extends SimpleModule {

    public GenericSafeDeserializerModule() {
        // Basic types
        addDeserializer(Boolean.class, new GenericSafeDeserializer<>(Boolean.class));
        addDeserializer(boolean.class, new GenericSafeDeserializer<>(Boolean.class));
        addDeserializer(Integer.class, new GenericSafeDeserializer<>(Integer.class));
        addDeserializer(int.class, new GenericSafeDeserializer<>(Integer.class));
        addDeserializer(BigDecimal.class, new GenericSafeDeserializer<>(BigDecimal.class));
        addDeserializer(UUID.class, new GenericSafeDeserializer<>(UUID.class));

        // Date
        addDeserializer(LocalDate.class, new GenericSafeDeserializer<>(LocalDate.class));

        // Enums
        setDeserializerModifier(new BeanDeserializerModifier() {
            @Override
            public JsonDeserializer<?> modifyEnumDeserializer(DeserializationConfig config,
                                                              JavaType type,
                                                              BeanDescription beanDesc,
                                                              JsonDeserializer<?> deserializer) {
                Class<?> rawClass = type.getRawClass();
                if (rawClass.isEnum()) {
                    return new GenericSafeDeserializer<>(rawClass);
                }
                return deserializer;
            }
        });
    }
}

