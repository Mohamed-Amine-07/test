package com.generix.legalreferential.service.dto.validation;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

/**
 * Test class for MatriculePlatformValidator to verify Flux 13 business rules.
 * Platform values 0000 and 9999 should be rejected in Flux 13.
 */
class MatriculePlatformValidatorTest {

    private MatriculePlatformValidator validator;

    @Mock
    private MatriculePlatformConstraint constraint;

    @Mock
    private ConstraintValidatorContext context;

    @Mock
    private ConstraintValidatorContext.ConstraintViolationBuilder violationBuilder;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        validator = new MatriculePlatformValidator();

        // Mock the constraint annotation
        org.mockito.Mockito.when(constraint.fieldName()).thenReturn("matriculePlateforme");
        validator.initialize(constraint);

        // Mock the context behavior
        org.mockito.Mockito.when(context.buildConstraintViolationWithTemplate(org.mockito.Mockito.anyString())).thenReturn(
            violationBuilder
        );
        org.mockito.Mockito.when(violationBuilder.addConstraintViolation()).thenReturn(context);
    }

    @Test
    void testValidPlatformValues() {
        // Valid 4-digit values (not 0000 or 9999)
        assertTrue(validator.isValid("1234", context));
        assertTrue(validator.isValid("0001", context));
        assertTrue(validator.isValid("9998", context));
        assertTrue(validator.isValid("5678", context));
    }

    @Test
    void testReservedPlatformValues_ShouldBeRejectedInFlux13() {
        // Reserved values should be rejected in Flux 13
        assertFalse(validator.isValid("0000", context));
        assertFalse(validator.isValid("9999", context));
    }

    @Test
    void testInvalidFormats() {
        // Invalid formats should be rejected
        assertFalse(validator.isValid("123", context)); // Too short
        assertFalse(validator.isValid("12345", context)); // Too long
        assertFalse(validator.isValid("abcd", context)); // Non-numeric
        assertFalse(validator.isValid("12a4", context)); // Mixed
    }

    @Test
    void testNullAndEmptyValues() {
        // Null and empty values should be allowed (handled by @NotNull if needed)
        assertTrue(validator.isValid(null, context));
        assertTrue(validator.isValid("", context));
        assertTrue(validator.isValid("   ", context));
    }
}
