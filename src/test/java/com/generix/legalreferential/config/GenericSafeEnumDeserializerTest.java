package com.generix.legalreferential.config;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.enumeration.NatureEtablissement;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GenericSafeEnumDeserializerTest {

    private GenericSafeEnumDeserializer natureDeserializer;
    private GenericSafeEnumDeserializer operationDeserializer;

    private ObjectMapper mapper;

    @BeforeEach
    void setUp() {
        natureDeserializer = new GenericSafeEnumDeserializer(NatureEtablissement.class);
        operationDeserializer = new GenericSafeEnumDeserializer(OperationEnum.class);
        mapper = new ObjectMapper();
    }

    @Test
    void testDeserialize_validValue_withFromValueMethod() throws Exception {
        JsonParser parser = createParser("\"Privé\"");
        parser.nextToken();

        Enum<?> result = natureDeserializer.deserialize(parser, mockContext());

        assertNotNull(result);
        assertEquals(NatureEtablissement.PRIV_, result);
    }

    @Test
    void testDeserialize_invalidValue_withFromValueMethod_flux13On_addsAlert() throws Exception {
        JsonParser parser = createParserWithField("codeRoutages[0].natureEtablissement", "Invalid");
        parser.nextToken(); // start object
        parser.nextToken(); // field name
        parser.nextToken(); // value

        try (
            MockedStatic<Flux13ContextHolder> flux13Mock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            flux13Mock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            Enum<?> result = natureDeserializer.deserialize(parser, mockContext());

            assertNull(result);

            alertMock.verify(() -> Flux13AlertException.addAlert(
                eq("NATUREETABLISSEMENT_INVALID_FORMAT"),
                eq("codeRoutages[0].natureEtablissement"),
                eq("La valeur 'Invalid' n'est pas valide pour le champ 'codeRoutages[0].natureEtablissement'. Les valeurs/formats autorisés sont : [Privé, Public]")
            ));
        }
    }

    @Test
    void testDeserialize_invalidValue_withFromValueMethod_flux13Off_throwsException() throws Exception {
        JsonParser parser = createParser("\"Invalid\"");
        parser.nextToken();

        try (MockedStatic<Flux13ContextHolder> flux13Mock = mockStatic(Flux13ContextHolder.class)) {
            flux13Mock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            InvalidFormatException ex = assertThrows(
                InvalidFormatException.class,
                () -> natureDeserializer.deserialize(parser, mockContext())
            );
            assertTrue(ex.getMessage().contains("Valeur inconnu"));
        }
    }

    @Test
    void testDeserialize_validValue_enumWithoutFromValueMethod() throws Exception {
        JsonParser parser = createParser("\"Creation\"");
        parser.nextToken();

        Enum<?> result = operationDeserializer.deserialize(parser, mockContext());

        assertNotNull(result);
        assertEquals(OperationEnum.CREATION, result);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Unknown", "BadValue", "Random"})
    void testDeserialize_enumWithoutFromValueMethod_invalidValue_flux13On(String invalidValue) throws Exception {
        JsonParser parser = createParser("\"" + invalidValue + "\"");
        parser.nextToken();

        try (
            MockedStatic<Flux13ContextHolder> flux13Mock = mockStatic(Flux13ContextHolder.class);
            MockedStatic<Flux13AlertException> alertMock = mockStatic(Flux13AlertException.class)
        ) {
            flux13Mock.when(Flux13ContextHolder::isFlux13).thenReturn(true);

            operationDeserializer.deserialize(parser, mockContext());

            alertMock.verify(() -> Flux13AlertException.addAlert(
                contains("INVALID_FORMAT"),
                anyString(),
                contains("n'est pas valide pour le champ")
            ));
        }
    }

    @Test
    void testSafeEnumValueOf_invalidValue_flux13Off_throwsException() throws Exception {
        JsonParser parser = createParser("\"Invalid\"");
        parser.nextToken();

        GenericSafeEnumDeserializer deserializer = new GenericSafeEnumDeserializer(OperationEnum.class);

        try (MockedStatic<Flux13ContextHolder> flux13Mock = mockStatic(Flux13ContextHolder.class)) {
            flux13Mock.when(Flux13ContextHolder::isFlux13).thenReturn(false);

            InvalidFormatException ex = assertThrows(
                InvalidFormatException.class,
                () -> deserializer.deserialize(parser, mockContext())
            );
            assertTrue(ex.getMessage().contains("Valeur inconnu"));
        }
    }

    @Test
    void testDeserialize_nullOrBlank_returnsNull() throws Exception {
        JsonParser parser = createParser("  ");
        parser.nextToken();

        Enum<?> result = natureDeserializer.deserialize(parser, mockContext());
        assertNull(result);
    }

    @Test
    void testBuildFieldPathAndExtractFieldName() throws Exception {
        JsonParser parser = createParser("{\"level1\":{\"level2\":{\"target\":\"value\"}}}");
        parser.nextToken(); // start object
        parser.nextToken(); // field name level1
        parser.nextToken(); // start object
        parser.nextToken(); // field name level2
        parser.nextToken(); // start object
        parser.nextToken(); // field name target
        parser.nextToken(); // value "value"

        String fieldPath = invokeBuildFieldPath(parser);
        assertEquals("level1.level2.target", fieldPath);

        String fieldName = invokeExtractFieldName(fieldPath);
        assertEquals("target", fieldName);
    }


    private JsonParser createParser(String json) throws IOException {
        return mapper.getFactory().createParser(new StringReader(json));
    }

    private JsonParser createParserWithField(String fieldName, String value) throws IOException {
        String json = String.format("{\"%s\":\"%s\"}", fieldName, value);
        return createParser(json);
    }

    private DeserializationContext mockContext() {
        return mock(DeserializationContext.class);
    }

    private String invokeBuildFieldPath(JsonParser parser) throws Exception {
        Method method = GenericSafeEnumDeserializer.class.getDeclaredMethod("buildFieldPath", JsonParser.class);
        method.setAccessible(true);
        return (String) method.invoke(natureDeserializer, parser);
    }

    private String invokeExtractFieldName(String path) throws Exception {
        Method method = GenericSafeEnumDeserializer.class.getDeclaredMethod("extractFieldName", String.class);
        method.setAccessible(true);
        return (String) method.invoke(natureDeserializer, path);
    }
}


