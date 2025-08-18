package com.generix.legalreferential.config.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.generix.legalreferential.dtov2.flux14v2.*;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Jackson module to handle simple JSON format for wrapper objects
 * Allows both simple format ("field": value) and wrapper format ("field": {"value": value})
 */
@Component
public class WrapperObjectModule extends SimpleModule {

    public WrapperObjectModule() {
        super("WrapperObjectModule");

        // Register deserializers for all wrapper objects
        addDeserializer(IdInstance.class, new SimpleValueDeserializer<IdInstance>() {
            @Override
            protected IdInstance createInstance(JsonNode node) {
                IdInstance instance = new IdInstance();
                instance.setValue(node.asInt());
                return instance;
            }
        });

        addDeserializer(MatriculePlateforme.class, new SimpleValueDeserializer<MatriculePlateforme>() {
            @Override
            protected MatriculePlateforme createInstance(JsonNode node) {
                MatriculePlateforme instance = new MatriculePlateforme();
                instance.setValue(node.asText());
                return instance;
            }
        });

        addDeserializer(Siren.class, new SimpleValueDeserializer<Siren>() {
            @Override
            protected Siren createInstance(JsonNode node) {
                Siren instance = new Siren();
                instance.setValue(node.asText());
                return instance;
            }
        });

        addDeserializer(Siret.class, new SimpleValueDeserializer<Siret>() {
            @Override
            protected Siret createInstance(JsonNode node) {
                Siret instance = new Siret();
                instance.setValue(node.asText());
                return instance;
            }
        });

        addDeserializer(IdentifiantRoutage.class, new SimpleValueDeserializer<IdentifiantRoutage>() {
            @Override
            protected IdentifiantRoutage createInstance(JsonNode node) {
                IdentifiantRoutage instance = new IdentifiantRoutage();
                instance.setValue(node.asText());
                return instance;
            }
        });

        addDeserializer(FormatDate.class, new SimpleValueDeserializer<FormatDate>() {
            @Override
            protected FormatDate createInstance(JsonNode node) {
                FormatDate instance = new FormatDate();
                String dateString = node.asText();
                LocalDate date = LocalDate.parse(dateString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                instance.setValue(date);
                return instance;
            }
        });

        addDeserializer(RaisonSocialePlateforme.class, new SimpleValueDeserializer<RaisonSocialePlateforme>() {
            @Override
            protected RaisonSocialePlateforme createInstance(JsonNode node) {
                RaisonSocialePlateforme instance = new RaisonSocialePlateforme();
                instance.setValue(node.asText());
                return instance;
            }
        });
    }

    /**
     * Abstract deserializer that handles both simple and wrapper formats
     */
    private abstract static class SimpleValueDeserializer<T> extends JsonDeserializer<T> {

        @Override
        public T deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            JsonNode node = p.getCodec().readTree(p);

            if (node.isValueNode()) {
                // Simple format: "field": value
                return createInstance(node);
            } else if (node.isObject() && node.has("value")) {
                // Wrapper format: "field": {"value": value}
                return createInstance(node.get("value"));
            } else {
                throw new IllegalArgumentException("Invalid format. Expected simple value or {value: ...}");
            }
        }

        protected abstract T createInstance(JsonNode node);
    }
}
