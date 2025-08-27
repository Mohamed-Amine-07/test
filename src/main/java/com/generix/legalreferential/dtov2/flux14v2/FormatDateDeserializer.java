package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;


import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Custom deserializer for FormatDate that accepts only direct date strings:
 * - Direct date string: "2024-01-01"
 */
public class FormatDateDeserializer extends JsonDeserializer<FormatDate> {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public FormatDate deserialize(JsonParser parser, DeserializationContext context) throws IOException {
        JsonNode node = parser.getCodec().readTree(parser);

        if (node.isTextual()) {
            // Direct date string: "2024-01-01"
            String dateString = node.asText();
            LocalDate date = LocalDate.parse(dateString, DATE_FORMATTER);
            return new FormatDate(date);
        } else {
            throw new IOException("Invalid date format. Expected a date string in 'yyyy-MM-dd' format, got: " + node.toString());
        }
    }
}
