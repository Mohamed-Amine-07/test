package com.generix.legalreferential.servicev2.validation;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyPeriodeEffet;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.openapitools.jackson.nullable.JsonNullable;

public class ExtentionFlux13ModificationValidatorTest {

    private ExtentionFlux13ModificationValidator validator;

    @Mock
    private AddressLineService addressLineService;

    @Mock
    private IGenericValidator validatorService;

    private LigneAnnuaireEtendueBody body;
    private CreateLigneAnnuaireBodyInformationAdressage info;
    private CreateLigneAnnuaireBodyPeriodeEffet periode;
    private AddressLineDTO addressLineDTO;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        validator = new ExtentionFlux13ModificationValidator(addressLineService, validatorService);

        // Common body setup
        body = new LigneAnnuaireEtendueBody();
        info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiren("123456789");
        info.setSiret("12345678900000");
        info.setIdentifiantRoutage("ROUTAGE");
        info.setSuffixeAdressage("001");
        info.setMatriculePlateforme("PLAT");

        periode = new CreateLigneAnnuaireBodyPeriodeEffet();
        periode.setDateDebutEffet(LocalDate.now().minusDays(5));
        periode.setDateFinEffet(JsonNullable.of(LocalDate.now().plusDays(10)));

        body.setInformationAdressage(info);
        body.setPeriodeEffet(periode);

        addressLineDTO = new AddressLineDTO();
        addressLineDTO.setEffectBeginDate(LocalDate.now().minusDays(5));
    }

    @Test
    void shouldThrow_whenAddressLineNotFound() {
        when(
            addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                anyString(),
                anyString(),
                anyString(),
                anyString(),
                anyString()
            )
        ).thenReturn(Optional.empty());

        validator.validate(body, 0, new BatchImportContent());

        boolean addressLineNotFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(f -> "ADDRESS_LINE_NOT_EXIST_FOR_MODIFICATION".equals(f.title()) && f.field().matches("lignesAdressage\\[\\d+\\]"));

        Assertions.assertTrue(addressLineNotFound);
    }

    @Test
    void shouldThrow_whenOldDateFinExists() {
        when(
            addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                "123456789",
                LocalDate.now().minusDays(5).toString(),
                "12345678900000",
                "ROUTAGE",
                "001"
            )
        ).thenReturn(Optional.of(addressLineDTO));

        when(validatorService.hasOldDateFinWhenUpdatingDateFin(eq(addressLineDTO), eq(LocalDate.now().plusDays(10).toString()))).thenReturn(
            true
        );

        validator.validate(body, 1, new BatchImportContent());

        boolean endDateExists = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "END_DATE_ALREADY_EXISTS".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.periodeEffet.dateFinEffet")
            );

        Assertions.assertTrue(endDateExists);
    }

    @Test
    void shouldThrow_whenNewDateFinInvalid() {
        when(addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(any(), any(), any(), any(), any())).thenReturn(
            Optional.of(addressLineDTO)
        );

        when(validatorService.hasOldDateFinWhenUpdatingDateFin(eq(addressLineDTO), any())).thenReturn(false);

        when(validatorService.isNewDateFinValidWhenUpdating(eq(addressLineDTO), any())).thenReturn(false);

        validator.validate(body, 2, new BatchImportContent());

        boolean newEndDateInvalid = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f -> "INVALID_NEW_END_DATE".equals(f.title()) && f.field().matches("lignesAdressage\\[\\d+\\]\\.periodeEffet.dateFinEffet")
            );

        Assertions.assertTrue(newEndDateInvalid);
    }

    @Test
    void shouldThrow_whenPlatformUpdateNotAllowed() {
        when(addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(any(), any(), any(), any(), any())).thenReturn(
            Optional.of(addressLineDTO)
        );

        when(validatorService.hasOldDateFinWhenUpdatingDateFin(eq(addressLineDTO), any())).thenReturn(false);

        when(validatorService.isNewDateFinValidWhenUpdating(eq(addressLineDTO), any())).thenReturn(true);

        when(validatorService.isAbleToUpdatePlatform(any(), any())).thenReturn(false);

        validator.validate(body, 3, new BatchImportContent());

        boolean platformUpdateNotAllowed = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "CANNOT_UPDATE_PLATFORM_AFTER_EFFECT_BEGIN_DATE".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.matriculePlateforme")
            );
        Assertions.assertTrue(platformUpdateNotAllowed);
    }

    @Test
    void shouldPassValidation_whenAllChecksPass() {
        when(addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(any(), any(), any(), any(), any())).thenReturn(
            Optional.of(addressLineDTO)
        );

        when(validatorService.hasOldDateFinWhenUpdatingDateFin(eq(addressLineDTO), any())).thenReturn(false);

        when(validatorService.isNewDateFinValidWhenUpdating(eq(addressLineDTO), any())).thenReturn(true);

        when(validatorService.isAbleToUpdatePlatform(any(), any())).thenReturn(true);

        // No exception expected
        validator.validate(body, 4, new BatchImportContent());
    }
}
