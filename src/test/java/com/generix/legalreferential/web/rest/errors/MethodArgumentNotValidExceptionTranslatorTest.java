package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.dtov2.response.ErreurEtendue;
import com.generix.legalreferential.dtov2.response.FieldErrorV2;
import com.generix.legalreferential.service.common.UtilsService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.NativeWebRequest;

import java.lang.reflect.Method;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MethodArgumentNotValidExceptionTranslatorTest {

    private MethodArgumentNotValidExceptionTranslator translator;
    private BindingResult bindingResult;
    private NativeWebRequest webRequest;

    @BeforeEach
    void setUp() {
        translator = new MethodArgumentNotValidExceptionTranslator();
        bindingResult = mock(BindingResult.class);
        webRequest = mock(NativeWebRequest.class);
    }

    // Test Case: Single field error "must not be null" triggers default error path
    @Test
    void testHandleMethodArgumentNotValidException_DefaultError_SingleFieldNotNull() {
        FieldError fieldError = new FieldError("object", "name", "must not be null");
        when(bindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fieldError));

        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);
        when(ex.getStatusCode()).thenReturn(HttpStatus.BAD_REQUEST);

        try (MockedStatic<UtilsService> utilsMock = Mockito.mockStatic(UtilsService.class)) {
            utilsMock.when(UtilsService::getCurrentRequestUri).thenReturn(URI.create("/test"));

            ResponseEntity<Erreur> response = translator.handleMethodArgumentNotValidException(ex, webRequest);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody().getTitre()).isEqualTo("NAME_NOTNULL");
            assertThat(response.getBody().getDetail()).isEqualTo("must not be null");
        }
    }

    // Test Case: Multiple field errors trigger aggregation logic in default error path
    @Test
    void testHandleMethodArgumentNotValidException_DefaultError_MultipleFields() {
        FieldError fe1 = new FieldError("obj", "field1", "error1");
        FieldError fe2 = new FieldError("obj", "field2", "error2");
        when(bindingResult.getFieldErrors()).thenReturn(Arrays.asList(fe1, fe2));

        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);
        when(ex.getStatusCode()).thenReturn(HttpStatus.BAD_REQUEST);

        try (MockedStatic<UtilsService> utilsMock = Mockito.mockStatic(UtilsService.class)) {
            utilsMock.when(UtilsService::getCurrentRequestUri).thenReturn(null);

            ResponseEntity<Erreur> response = translator.handleMethodArgumentNotValidException(ex, webRequest);

            Assertions.assertNotNull(response.getBody());
            assertThat(response.getBody().getTitre()).isEqualTo("VALIDATION_FAILED");
            assertThat(response.getBody().getDetail()).contains("'field1': error1", "'field2': error2");
            assertThat(response.getBody().getInstance()).isEmpty();
        }
    }

    // Test Case: Flux13 error path with alerts triggers ErreurEtendue with alerts included
    @Test
    void testHandleMethodArgumentNotValidException_Flux13Error_WithAlerts() {
        BatchImportContent target = new BatchImportContent();
        FieldError fe = new FieldError("obj", "field", "invalid");
        when(bindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fe));

        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);
        when(ex.getTarget()).thenReturn(target);
        when(ex.getStatusCode()).thenReturn(HttpStatus.BAD_REQUEST);

        FieldErrorV2 alert = new FieldErrorV2("CODE_ALERT", "field", "msg");
        Flux13AlertException.getAlerts().add(alert);

        ResponseEntity<Erreur> response = translator.handleMethodArgumentNotValidException(ex, webRequest);

        assertThat(response.getBody()).isInstanceOf(ErreurEtendue.class);
        ErreurEtendue etendue = (ErreurEtendue) response.getBody();
        Assertions.assertNotNull(etendue);
        assertThat(etendue.getFieldErrors()).contains(alert);

        Flux13AlertException.clearAlerts();
    }

    // Test Case: Parameterized test for generateFlux13ErrorCode and isFromFlux13 with multiple string inputs
    @ParameterizedTest
    @ValueSource(strings = {"Privé", "Privée", "Public"})
    void testGenerateFlux13ErrorCode_andIsFromFlux13(String value) throws Exception {
        FieldError fe = new FieldError("obj", "batch[0].field", "must not be null", false, null, null, value);

        Method method = MethodArgumentNotValidExceptionTranslator.class
            .getDeclaredMethod("generateFlux13ErrorCode", FieldError.class);
        method.setAccessible(true);
        String code = (String) method.invoke(translator, fe);

        assertThat(code).contains("_INVALID");
    }

    // Test Case: Private method buildDefaultError for custom error messages
    @Test
    void testBuildDefaultError_CustomMessage() throws Exception {
        FieldError fe = new FieldError("obj", "fieldX", "wrong");
        when(bindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fe));
        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);

        Method method = MethodArgumentNotValidExceptionTranslator.class
            .getDeclaredMethod("buildDefaultError", MethodArgumentNotValidException.class,
                HttpStatus.class, String.class, String.class);
        method.setAccessible(true);

        Erreur erreur = (Erreur) method.invoke(translator, ex, HttpStatus.BAD_REQUEST, "type", "/instance");
        assertThat(erreur.getTitre()).isEqualTo("FIELDX_INVALID");
        assertThat(erreur.getDetail()).contains("Erreur de validation");
    }

    // Test Case: Private static method isFromFlux13 returns false for null target
    @Test
    void testIsFromFlux13_WithNullTarget() {
        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getTarget()).thenReturn(null);
        when(ex.getBindingResult()).thenReturn(bindingResult);

        try {
            Method method = MethodArgumentNotValidExceptionTranslator.class
                .getDeclaredMethod("isFromFlux13", MethodArgumentNotValidException.class);
            method.setAccessible(true);
            boolean result = (boolean) method.invoke(translator, ex);
            assertThat(result).isFalse();
        } catch (Exception e) {
            Assertions.fail("Reflection call failed", e);
        }
    }

    // Test Case: Private method buildFlux13Error without alerts returns field errors
    @Test
    void testBuildFlux13Error_NoAlerts() throws Exception {
        FieldError fe = new FieldError("obj", "fieldX", "msg");
        when(bindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fe));
        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);

        Method method = MethodArgumentNotValidExceptionTranslator.class
            .getDeclaredMethod("buildFlux13Error", MethodArgumentNotValidException.class, HttpStatus.class, String.class, String.class);
        method.setAccessible(true);
        ErreurEtendue erreur = (ErreurEtendue) method.invoke(translator, ex, HttpStatus.BAD_REQUEST, "type", "/instance");
        assertThat(erreur.getFieldErrors()).isNotEmpty();
    }
}

