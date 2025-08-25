package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.dtov2.response.ErreurEtendue;
import com.generix.legalreferential.dtov2.response.FieldErrorV2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class Flux13ExceptionTranslatorTest {

    private Flux13ExceptionTranslator translator;
    private NativeWebRequest request;

    @BeforeEach
    void setUp() {
        translator = new Flux13ExceptionTranslator();
        request = mock(NativeWebRequest.class);
        Flux13AlertException.clearAlerts(); // Clear global alerts before each test
    }

    @Test
    void testHandleFlow13AlertException_withSingleAlert_andEnglishHeader() {
        // Arrange
        Flux13AlertException.addAlert("Title1", "field1", "Detail1");
        Flux13AlertException ex = new Flux13AlertException();

        when(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).thenReturn("en");

        // Act
        ResponseEntity<?> response = translator.handleFlow13AlertException(ex, request);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("en", response.getHeaders().getFirst(HttpHeaders.CONTENT_LANGUAGE));

        var body = response.getBody();
        assertInstanceOf(ErreurEtendue.class, body);
        ErreurEtendue erreur = (ErreurEtendue) body;

        assertEquals("INVALID_REQUEST_PAYLOAD", erreur.getTitre());
        assertEquals("Le contenu de la requête est invalide : certains champs manquants ou incorrects.", erreur.getDetail());
        assertEquals(List.of(new FieldErrorV2("Title1", "field1", "Detail1")), erreur.getFieldErrors());

        // Ensure alerts cleared
        assertTrue(Flux13AlertException.getAlerts().isEmpty());
    }

    @Test
    void testHandleFlow13AlertException_withMultipleAlerts_andDefaultFrench() {
        // Arrange
        Flux13AlertException.addAlert("Title1", "field1", "Detail1");
        Flux13AlertException.addAlert("Title2", "field2", "Detail2");
        Flux13AlertException ex = new Flux13AlertException();

        when(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).thenReturn(null); // default language

        // Act
        ResponseEntity<?> response = translator.handleFlow13AlertException(ex, request);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("fr", response.getHeaders().getFirst(HttpHeaders.CONTENT_LANGUAGE));

        var body = (ErreurEtendue) response.getBody();
        assertNotNull(body);
        assertEquals(Arrays.asList(
            new FieldErrorV2("Title1", "field1", "Detail1"),
            new FieldErrorV2("Title2", "field2", "Detail2")
        ), body.getFieldErrors());

        assertTrue(Flux13AlertException.getAlerts().isEmpty());
    }

    @ParameterizedTest
    @NullAndEmptySource
    void testHandleFlow13AlertException_nullOrEmptyAcceptLanguage(String headerValue) {
        // Arrange
        Flux13AlertException ex = new Flux13AlertException();
        when(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).thenReturn(headerValue);

        // Act
        ResponseEntity<?> response = translator.handleFlow13AlertException(ex, request);

        // Assert
        assertEquals("fr", response.getHeaders().getFirst(HttpHeaders.CONTENT_LANGUAGE));
    }

    @Test
    void testHandleFlow13AlertException_alertsSnapshotIsolation() {
        // Arrange
        Flux13AlertException.addAlert("TitleX", "fieldX", "DetailX");
        Flux13AlertException ex1 = new Flux13AlertException();
        Flux13AlertException ex2 = new Flux13AlertException();

        when(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).thenReturn("fr");

        // Act
        ResponseEntity<?> response1 = translator.handleFlow13AlertException(ex1, request);
        ResponseEntity<?> response2 = translator.handleFlow13AlertException(ex2, request);

        // Assert that each call has independent snapshots
        var body1 = (ErreurEtendue) response1.getBody();
        var body2 = (ErreurEtendue) response2.getBody();

        assertNotNull(body1);
        assertEquals(1, body1.getFieldErrors().size());
        assertNotNull(body2);
        assertTrue(body2.getFieldErrors().isEmpty());
    }

    @Test
    void testHandleFlow13AlertException_withNoAlerts() {
        // Arrange
        Flux13AlertException ex = new Flux13AlertException();
        when(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).thenReturn("fr");

        // Act
        ResponseEntity<?> response = translator.handleFlow13AlertException(ex, request);

        // Assert
        var body = (ErreurEtendue) response.getBody();
        assertNotNull(body);
        assertTrue(body.getFieldErrors().isEmpty());
    }
}


