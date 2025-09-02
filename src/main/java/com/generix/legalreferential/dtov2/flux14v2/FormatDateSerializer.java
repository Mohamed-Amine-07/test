package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

/**
 * Custom serializer for FormatDate that outputs direct date strings:
 * - Outputs: "2024-01-01" (instead of {"value": "2024-01-01"})
 */
public class FormatDateSerializer extends JsonSerializer<FormatDate> {

    @Override
    public void serialize(FormatDate value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value == null || value.getValue() == null) {
            gen.writeNull();
        } else {
            gen.writeString(value.getValue().toString());
        }
    }
}
