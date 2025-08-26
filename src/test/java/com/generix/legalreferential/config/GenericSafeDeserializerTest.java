package com.generix.legalreferential.config;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GenericSafeDeserializerTest {

    private GenericSafeDeserializer<SampleEnum> enumWithFromValue;
    private GenericSafeDeserializer<NoFromValueEnum> enumWithoutFromValue;
    private GenericSafeDeserializer<PrivateFromValueEnum> enumPrivateFromValue;
    private GenericSafeDeserializer<Boolean> booleanDeserializer;
    private GenericSafeDeserializer<Boolean> booleanPrimitiveDeserializer;
    private GenericSafeDeserializer<LocalDate> dateDeserializer;
    private GenericSafeDeserializer<Integer> intDeserializer;
    private GenericSafeDeserializer<Integer> intPrimitiveDeserializer;
    private GenericSafeDeserializer<BigDecimal> bigDecimalDeserializer;
    private GenericSafeDeserializer<UUID> uuidDeserializer;
    private GenericSafeDeserializer<Double> unsupportedDoubleDeserializer;

    private ObjectMapper mapper;

    @BeforeEach
    void setUp() {
        enumWithFromValue = new GenericSafeDeserializer<>(SampleEnum.class);
        enumWithoutFromValue = new GenericSafeDeserializer<>(NoFromValueEnum.class);
        enumPrivateFromValue = new GenericSafeDeserializer<>(PrivateFromValueEnum.class);
        booleanDeserializer = new GenericSafeDeserializer<>(Boolean.class);
        booleanPrimitiveDeserializer = new GenericSafeDeserializer<>(boolean.class);
        dateDeserializer = new GenericSafeDeserializer<>(LocalDate.class);
        intDeserializer = new GenericSafeDeserializer<>(Integer.class);
        intPrimitiveDeserializer = new GenericSafeDeserializer<>(int.class);
        bigDecimalDeserializer = new GenericSafeDeserializer<>(BigDecimal.class);
        uuidDeserializer = new GenericSafeDeserializer<>(UUID.class);
        unsupportedDoubleDeserializer = new GenericSafeDeserializer<>(Double.class);

        mapper = new ObjectMapper();
    }

    // ---------- NULL / BLANK ----------
    @Test
    void deserialize_shouldReturnNull_whenValueIsNull() throws Exception {
        // Arrange
        JsonParser parser = mock(JsonParser.class);
        when(parser.getValueAsString()).thenReturn(null);
        DeserializationContext ctxt = mock(DeserializationContext.class);

        // Act
        SampleEnum result = enumWithFromValue.deserialize(parser, ctxt);

        // Assert
        assertNull(result);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t"})
    void deserialize_shouldReturnNull_whenValueIsBlank(String value) throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser(value);

        // Act
        SampleEnum result = enumWithFromValue.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertNull(result);
    }

    // ---------- ENUM: fromValue() disponible ----------
    @Test
    void enum_fromValue_valid() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("A");

        // Act
        SampleEnum result = enumWithFromValue.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(SampleEnum.A, result);
    }

    @Test
    void enum_fromValue_invalid_flux13Off_shouldThrowInvalidFormatException() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("Invalid");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            InvalidFormatException ex = assertThrows(
                InvalidFormatException.class,
                () -> enumWithFromValue.deserialize(parser, mock(DeserializationContext.class))
            );
            assertEquals("Invalid", ex.getValue());
            assertEquals(SampleEnum.class, ex.getTargetType());
            assertTrue(ex.getMessage().contains("Invalid value"));
        }
    }

    @Test
    void enum_fromValue_invalid_flux13On_shouldAddAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"myField\":\"Invalid\"}", "myField");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            SampleEnum result = enumWithFromValue.deserialize(parser, mock(DeserializationContext.class));

            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("MYFIELD_INVALID_FORMAT"),
                contains("myField"),
                contains("n'est pas valide")
            ));
        }
    }

    // ---------- ENUM: sans fromValue() -> fallback Enum.valueOf ----------
    @Test
    void enum_withoutFromValue_valid_shouldUseEnumValueOf() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("X");

        // Act
        NoFromValueEnum result = enumWithoutFromValue.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(NoFromValueEnum.X, result);
    }

    @Test
    void enum_withoutFromValue_invalid_flux13Off_shouldThrow() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("UNKNOWN");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            assertThrows(InvalidFormatException.class, () -> enumWithoutFromValue.deserialize(parser, mock(DeserializationContext.class)));
        }
    }

    @Test
    void enum_withPrivateFromValue_method_illegalAccess_shouldFallbackToEnumValueOf() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("P");

        // Act
        PrivateFromValueEnum result = enumPrivateFromValue.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(PrivateFromValueEnum.P, result);
    }

    // ---------- BOOLEAN ----------
    @ParameterizedTest
    @ValueSource(strings = {"true", "false", " TRUE ", "FALSE"})
    void boolean_validValues_shouldDeserialize(String input) throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser(input);

        // Act
        Boolean result = booleanDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(Boolean.parseBoolean(input.trim().toLowerCase()), result);
    }

    @Test
    void boolean_invalid_flux13Off_shouldThrow() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("notBool");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            InvalidFormatException ex = assertThrows(
                InvalidFormatException.class,
                () -> booleanDeserializer.deserialize(parser, mock(DeserializationContext.class))
            );
            assertEquals(Boolean.class, ex.getTargetType());
            assertEquals("notbool", ex.getValue()); // it becomes "notbool" because we are doing "value.trim().toLowerCase()" in booleanDeserializer
        }
    }

    @Test
    void boolean_invalid_flux13On_shouldAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"flag\":\"oops\"}", "flag");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            Boolean result = booleanDeserializer.deserialize(parser, mock(DeserializationContext.class));
            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("FLAG_INVALID_FORMAT"),
                contains("flag"),
                contains("[true, false]")
            ));
        }
    }

    @Test
    void booleanPrimitive_valid_shouldDeserialize() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("true");

        // Act
        Object result = booleanPrimitiveDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(Boolean.TRUE, result);
    }

    // ---------- LOCALDATE ----------
    @Test
    void localDate_valid_shouldDeserialize() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("2025-08-26");

        // Act
        LocalDate result = dateDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(LocalDate.of(2025, 8, 26), result);
    }

    @Test
    void localDate_invalid_flux13Off_shouldThrow() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("invalid-date");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            assertThrows(InvalidFormatException.class, () -> dateDeserializer.deserialize(parser, mock(DeserializationContext.class)));
        }
    }

    @Test
    void localDate_invalid_flux13On_shouldAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"dateField\":\"invalid-date\"}", "dateField");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            LocalDate result = dateDeserializer.deserialize(parser, mock(DeserializationContext.class));
            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("DATEFIELD_INVALID_FORMAT"),
                contains("dateField"),
                contains("yyyy-MM-dd")
            ));
        }
    }

    // ---------- INTEGER ----------
    @Test
    void integer_valid_shouldDeserialize() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("123");

        // Act
        Integer result = intDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(123, result);
    }

    @Test
    void integerPrimitive_valid_shouldDeserialize() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("456");

        // Act
        Object result = intPrimitiveDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(456, result);
    }

    @Test
    void integer_invalid_flux13Off_shouldThrow() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("12x");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            assertThrows(InvalidFormatException.class, () -> intDeserializer.deserialize(parser, mock(DeserializationContext.class)));
        }
    }

    @Test
    void integer_invalid_flux13On_shouldAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"age\":\"xx\"}", "age");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            Integer result = intDeserializer.deserialize(parser, mock(DeserializationContext.class));
            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("AGE_INVALID_FORMAT"),
                contains("age"),
                contains("Integer")
            ));
        }
    }

    // ---------- BIGDECIMAL ----------
    @Test
    void bigDecimal_valid_shouldDeserialize() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("123.45");

        // Act
        BigDecimal result = bigDecimalDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(new BigDecimal("123.45"), result);
    }

    @Test
    void bigDecimal_invalid_flux13Off_shouldThrow() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("abc");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            assertThrows(InvalidFormatException.class, () -> bigDecimalDeserializer.deserialize(parser, mock(DeserializationContext.class)));
        }
    }

    @Test
    void bigDecimal_invalid_flux13On_shouldAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"amount\":\"oops\"}", "amount");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            BigDecimal result = bigDecimalDeserializer.deserialize(parser, mock(DeserializationContext.class));
            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("AMOUNT_INVALID_FORMAT"),
                contains("amount"),
                contains("BigDecimal")
            ));
        }
    }

    // ---------- UUID ----------
    @Test
    void uuid_valid_shouldDeserialize() throws Exception {
        // Arrange
        String id = UUID.randomUUID().toString();
        JsonParser parser = createStringValueParser(id);

        // Act
        UUID result = uuidDeserializer.deserialize(parser, mock(DeserializationContext.class));

        // Assert
        assertEquals(UUID.fromString(id), result);
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid", "!!bad!!", "123", "00000000-0000-0000-0000-00000000000Z"})
    void uuid_invalid_flux13Off_shouldThrow(String value) throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser(value);

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            assertThrows(InvalidFormatException.class, () -> uuidDeserializer.deserialize(parser, mock(DeserializationContext.class)));
        }
    }

    @Test
    void uuid_invalid_flux13On_shouldAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"id\":\"oops\"}", "id");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            UUID result = uuidDeserializer.deserialize(parser, mock(DeserializationContext.class));
            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("ID_INVALID_FORMAT"),
                contains("id"),
                contains("UUID")
            ));
        }
    }

    // ---------- TYPE NON SUPPORTÉ ----------
    @Test
    void unsupportedType_flux13Off_shouldThrow() throws Exception {
        // Arrange
        JsonParser parser = createStringValueParser("3.14");

        // Act + Assert
        try (MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class)) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            InvalidFormatException ex = assertThrows(
                InvalidFormatException.class,
                () -> unsupportedDoubleDeserializer.deserialize(parser, mock(DeserializationContext.class))
            );
            assertEquals(Double.class, ex.getTargetType());
            assertEquals("3.14", ex.getValue());
        }
    }

    @Test
    void unsupportedType_flux13On_shouldAlertAndReturnNull() throws Exception {
        // Arrange
        JsonParser parser = createObjectFieldStringParser("{\"rate\":\"3.14\"}", "rate");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            Double result = unsupportedDoubleDeserializer.deserialize(parser, mock(DeserializationContext.class));
            assertNull(result);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("RATE_INVALID_FORMAT"),
                contains("rate"),
                contains("Unsupported type")
            ));
        }
    }

    // ---------- MÉTHODES PRIVÉES: buildFieldPath / extractFieldName / handleInvalidValue (allowedValues null) ----------
    @Test
    void buildFieldPath_shouldReturnNestedPath_withArrayIndex() throws Exception {
        // Arrange
        String json = "{\"obj\":{\"arr\":[{\"field\":\"value\"}]}}";
        JsonParser parser = createObjectFieldStringParser(json, "field");

        // Act
        String path = invokePrivateBuildFieldPath(enumWithFromValue, parser);

        // Assert
        assertEquals("obj.arr[0].field", path);
    }

    @Test
    void extractFieldName_shouldReturnLastSegment_withoutIndexes() throws Exception {
        // Arrange
        String fieldPath = "a.b.c[12]";

        // Act
        String fieldName = invokePrivateExtractFieldName(enumWithFromValue, fieldPath);

        // Assert
        assertEquals("c", fieldName);
    }

    @Test
    void extractFieldName_shouldHandleSingleSegment() throws Exception {
        // Arrange
        String fieldPath = "single[5]";

        // Act
        String fieldName = invokePrivateExtractFieldName(enumWithFromValue, fieldPath);

        // Assert
        assertEquals("single", fieldName);
    }

    @Test
    void buildFieldPath_onRoot_shouldReturnEmptyString() throws Exception {
        // Arrange
        JsonParser parser = mapper.getFactory().createParser(new StringReader("\"text\""));
        parser.nextToken(); // move to VALUE_STRING

        // Act
        String path = invokePrivateBuildFieldPath(enumWithFromValue, parser);

        // Assert
        assertEquals("", path);
    }

    @Test
    void handleInvalidValue_allowedValuesNull_flux13On_shouldUseNonSpecifie() throws Exception {
        // Arrange
        String json = "{\"obj\":{\"arr\":[{\"field\":\"value\"}]}}";
        JsonParser parser = createObjectFieldStringParser(json, "field");

        // Act + Assert
        try (
            MockedStatic<Flux13ContextHolder> fluxMock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            fluxMock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            // Appel via réflexion: handleInvalidValue(JsonParser, String, String)
            Method m = GenericSafeDeserializer.class.getDeclaredMethod(
                "handleInvalidValue", JsonParser.class, String.class, String.class
            );
            m.setAccessible(true);
            Object ret = m.invoke(enumWithFromValue, parser, "bad", null);

            assertNull(ret);
            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("FIELD_INVALID_FORMAT"),
                contains("obj.arr[0].field"),
                contains("Non spécifié")
            ));
        }
    }

    // ---------- Helpers ----------
    private JsonParser createStringValueParser(String value) throws IOException {
        // Escape quotes and control characters
        String escaped = value
            .replace("\\", "\\\\")  // backslash
            .replace("\"", "\\\"")  // double quote
            .replace("\t", "\\t")   // tab
            .replace("\b", "\\b")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\f", "\\f");

        String json = "\"" + escaped + "\"";
        JsonParser parser = mapper.getFactory().createParser(new StringReader(json));
        parser.nextToken(); // VALUE_STRING
        return parser;
    }

    private JsonParser createObjectFieldStringParser(String json, String fieldName) throws IOException {
        JsonParser parser = mapper.getFactory().createParser(new StringReader(json));
        // Avance jusqu'à la valeur du champ demandé
        while (parser.nextToken() != null) {
            if (parser.currentToken() == com.fasterxml.jackson.core.JsonToken.FIELD_NAME && fieldName.equals(parser.getCurrentName())) {
                parser.nextToken(); // move to value
                break;
            }
        }
        return parser;
    }

    private String invokePrivateBuildFieldPath(Object target, JsonParser parser) throws Exception {
        Method m = GenericSafeDeserializer.class.getDeclaredMethod("buildFieldPath", JsonParser.class);
        m.setAccessible(true);
        return (String) m.invoke(target, parser);
    }

    private String invokePrivateExtractFieldName(Object target, String fieldPath) throws Exception {
        Method m = GenericSafeDeserializer.class.getDeclaredMethod("extractFieldName", String.class);
        m.setAccessible(true);
        return (String) m.invoke(target, fieldPath);
    }

    // ---------- Enums de support pour les tests ----------
    enum SampleEnum {
        A, B;

        public static SampleEnum fromValue(String v) {
            if ("A".equals(v)) return A;
            if ("B".equals(v)) return B;
            throw new IllegalArgumentException("Invalid");
        }
    }

    enum NoFromValueEnum {
        X, Y
    }

    enum PrivateFromValueEnum {
        P, Q;
        @SuppressWarnings("unused")
        private static PrivateFromValueEnum fromValue(String v) { // non accessible -> IllegalAccessException
            return "P".equals(v) ? P : Q;
        }
    }
}
