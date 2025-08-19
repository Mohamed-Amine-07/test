package com.generix.legalreferential.servicev2.validation;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyPeriodeEffet;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.openapitools.jackson.nullable.JsonNullable;

public class ExtentionFlux13CreationValidatorTest {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    private ExtentionFlux13CreationValidator validator;

    @Mock
    private IGenericValidator validatorService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        validator = new ExtentionFlux13CreationValidator(validatorService);
    }

    @Test
    void shouldThrowException_whenAddressLineAlreadyExists() {
        // Arrange
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody();
        CreateLigneAnnuaireBodyInformationAdressage info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiren("123456789");
        info.setSiret("12345678900000");
        info.setIdentifiantRoutage("ROUTAGE1");
        info.setSuffixeAdressage("001");
        info.setMatriculePlateforme("MPF001");

        CreateLigneAnnuaireBodyPeriodeEffet periode = new CreateLigneAnnuaireBodyPeriodeEffet();
        periode.setDateDebutEffet(LocalDate.now());
        periode.setDateFinEffet(JsonNullable.of(LocalDate.now().plusDays(1)));

        body.setInformationAdressage(info);
        body.setPeriodeEffet(periode);

        when(
            validatorService.isAddressLineExists(anyString(), anyString(), anyString(), anyString(), anyString(), anyString(), anyString())
        ).thenReturn(true);

        validator.validate(body, 0, new BatchImportContent());

        verify(validatorService).isAddressLineExists(
            "123456789",
            "001",
            "12345678900000",
            "ROUTAGE1",
            "MPF001",
            LocalDate.now().format(formatter),
            LocalDate.now().plusDays(1).format(formatter)
        );

        boolean siretNotFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "ADDRESS_LINE_NOT_UNIQUE_FOR_CREATION".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.identifiantRoutage")
            );

        assertTrue(siretNotFound);
    }

    @Test
    void shouldPassValidation_whenAddressLineDoesNotExist() {
        // Arrange
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody();
        CreateLigneAnnuaireBodyInformationAdressage info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiren("123456789");
        info.setSiret("12345678900000");
        info.setIdentifiantRoutage("ROUTAGE2");
        info.setSuffixeAdressage("002");
        info.setMatriculePlateforme("MPF002");

        CreateLigneAnnuaireBodyPeriodeEffet periode = new CreateLigneAnnuaireBodyPeriodeEffet();
        periode.setDateDebutEffet(LocalDate.now());
        periode.setDateFinEffet(JsonNullable.undefined());

        body.setInformationAdressage(info);
        body.setPeriodeEffet(periode);

        when(
            validatorService.isAddressLineExists(anyString(), anyString(), anyString(), anyString(), anyString(), anyString(), isNull())
        ).thenReturn(false);

        // Act + Assert: no exception
        validator.validate(body, 1, new BatchImportContent());

        verify(validatorService).isAddressLineExists(
            "123456789",
            "002",
            "12345678900000",
            "ROUTAGE2",
            "MPF002",
            LocalDate.now().format(formatter),
            null
        );
    }
}
