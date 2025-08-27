package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FormatDateDeserializerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldDeserializeDirectDateString() throws Exception {
        // Given
        String json = "\"2024-01-01\"";

        // When
        FormatDate result = objectMapper.readValue(json, FormatDate.class);

        // Then
        assertThat(result.getValue()).isEqualTo(LocalDate.of(2024, 1, 1));
    }

    @Test
    void shouldRejectWrapperObject() throws Exception {
        // Given
        String json = "{\"value\":\"2024-01-01\"}";

        // When & Then
        assertThatThrownBy(() -> objectMapper.readValue(json, FormatDate.class))
            .isInstanceOf(Exception.class)
            .hasMessageContaining("Invalid date format");
    }

    @Test
    void shouldSerializeToDirectDateString() throws Exception {
        // Given
        FormatDate formatDate = new FormatDate(LocalDate.of(2024, 1, 1));

        // When
        String json = objectMapper.writeValueAsString(formatDate);

        // Then
        assertThat(json).isEqualTo("\"2024-01-01\"");
    }

    @Test
    void shouldSerializeAndDeserializeCorrectly() throws Exception {
        // Given
        FormatDate original = new FormatDate(LocalDate.of(2024, 1, 1));

        // When - serialize then deserialize
        String json = objectMapper.writeValueAsString(original);
        FormatDate result = objectMapper.readValue(json, FormatDate.class);

        // Then
        assertThat(result.getValue()).isEqualTo(original.getValue());
    }
}
