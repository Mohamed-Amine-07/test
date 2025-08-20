package com.generix.legalreferential.servicev2.validation;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyPeriodeEffet;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.service.version.RoutingCodeService;
import com.generix.legalreferential.service.version.SirenService;
import com.generix.legalreferential.service.version.SiretService;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

class ExtentionFlux13AddressLineValidatorTest {

    private IGenericValidator validatorService;
    private AddressLineService addressLineService;
    private SirenService sirenService;
    private SiretService siretService;
    private RoutingCodeService routingCodeService;
    private ExtentionFlux13OperationValidatorFactory operationValidatorFactory;
    private ExtentionFlux13OperationValidationStrategy operationValidatorStrategy;
    private ExtentionFlux13AddressLineValidator validator;

    @BeforeEach
    void setup() {
        validatorService = mock(IGenericValidator.class);
        addressLineService = mock(AddressLineService.class);
        sirenService = mock(SirenService.class);
        siretService = mock(SiretService.class);
        routingCodeService = mock(RoutingCodeService.class);
        operationValidatorFactory = mock(ExtentionFlux13OperationValidatorFactory.class);
        operationValidatorStrategy = mock(ExtentionFlux13OperationValidationStrategy.class);

        validator = new ExtentionFlux13AddressLineValidator(
            validatorService,
            addressLineService,
            sirenService,
            siretService,
            routingCodeService,
            operationValidatorFactory
        );

        when(operationValidatorFactory.getValidator(any())).thenReturn(operationValidatorStrategy);
    }

    @Test
    void validate_shouldAddAlert_whenSiretAndSuffixCoexist() {
        var info = createInfo("12345678901234", "suffix");
        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(info.getSiret(), info.getSuffixeAdressage())).thenReturn(true);

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        assertTrue(
            Flux13AlertException.getAlerts()
                .stream()
                .anyMatch(
                    a ->
                        a.title().equals("ADDRESS_SUFFIX_NOT_ALLOWED_WITH_SIRET") &&
                        a.field().matches("lignesAdressage\\[\\d+\\].informationAdressage")
                )
        );
    }

    @Test
    void validate_shouldThrow_whenSiretDoesNotStartWithSiren() {
        var info = createInfo("12345678901234", null);
        info.setSiren("987654321");

        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(info.getSiret(), null)).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(info.getSiren(), info.getSiret())).thenReturn(false);

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "SIRET_DOES_NOT_START_WITH_SIREN".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.siret")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldThrow_whenRoutingCodeExistsWithoutSiret() {
        var info = createInfo(null, null);
        info.setIdentifiantRoutage("route123");

        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(null, null)).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(null, "route123")).thenReturn(true);

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "ROUTING_CODE_NOT_ALLOWED_WITHOUT_SIRET".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldThrow_whenDateRangeInvalidForCreation() {
        var info = createInfo("12345678901234", null);
        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(any(), any())).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(any(), any())).thenReturn(false);
        when(validatorService.isPlatformPresent(any())).thenReturn(true);
        when(sirenService.findLatestActiveSiren(any())).thenReturn(Optional.of(createSirenDto(100100100L)));
        when(siretService.findLatestActiveSiret(any())).thenReturn(Optional.of(createSiretDto(100100100L)));
        when(routingCodeService.findByRoutingCodeIDAndSiret(any(), any())).thenReturn(Optional.empty());

        // invalid date range for creation
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(false);

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f -> "INVALID_DATE_RANGE_CREATION".equals(f.title()) && f.field().matches("lignesAdressage\\[\\d+\\]\\.periodeEffet")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldThrow_whenPlatformNotPresent() {
        var info = createInfo("12345678901234", null);
        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(any(), any())).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(any(), any())).thenReturn(false);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(any())).thenReturn(false);

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "PLATFORM_NOT_FOUND".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.matriculePlateforme")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldThrow_whenSirenNotPresentOrInactive() {
        var info = createInfo("12345678901234", null);
        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(any(), any())).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(any(), any())).thenReturn(false);
        when(validatorService.isPlatformPresent(any())).thenReturn(true);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(sirenService.findLatestActiveSiren(any())).thenReturn(Optional.empty());

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f -> "SIREN_NOT_FOUND".equals(f.title()) && f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.siren")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldThrow_whenSiretNotPresentOrInactive() {
        var info = createInfo("12345678901234", null);
        var sirenDto = createSirenDto(100100100L);
        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(any(), any())).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(any(), any())).thenReturn(false);
        when(validatorService.isPlatformPresent(any())).thenReturn(true);
        when(sirenService.findLatestActiveSiren(any())).thenReturn(Optional.of(sirenDto));
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(siretService.findLatestActiveSiret(any())).thenReturn(Optional.empty());

        var dto = createBatchImportWithSingleLigne(obj);

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f -> "SIRET_NOT_FOUND".equals(f.title()) && f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.siret")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldThrow_whenRoutingCodeNotPresentInDbOrDto() {
        var info = createInfo("12345678901234", null);
        info.setIdentifiantRoutage("route123");
        var obj = createLigne(info, OperationEnum.CREATION);

        when(validatorService.isSiretAndSuffixeCoexist(any(), any())).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(any(), any())).thenReturn(false);
        when(validatorService.isPlatformPresent(any())).thenReturn(true);
        when(sirenService.findLatestActiveSiren(any())).thenReturn(Optional.of(createSirenDto(100100100L)));
        when(siretService.findLatestActiveSiret(any())).thenReturn(Optional.of(createSiretDto(100100100L)));
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(routingCodeService.findByRoutingCodeIDAndSiret(any(), any())).thenReturn(Optional.empty());

        // DTO does not contain routing code active either
        var dto = new BatchImportContent();
        dto.setCodesRoutage(List.of());

        validator.validate(obj, 0, dto);

        boolean alertFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "ROUTING_CODE_NOT_FOUND_ACTIVE".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\]\\.informationAdressage.identifiantRoutage")
            );

        assertTrue(alertFound, "L'alerte attendue n'a pas été trouvée");
    }

    @Test
    void validate_shouldCallOperationValidator() {
        var info = createInfo("12345678901234", null);
        var obj = createLigne(info, OperationEnum.CREATION);
        var dto = createBatchImportWithSingleLigne(obj);

        when(validatorService.isSiretAndSuffixeCoexist(any(), any())).thenReturn(false);
        when(validatorService.isSiretStartsWithSiren(any(), any())).thenReturn(true);
        when(validatorService.isRoutingCodeExistWithoutSiret(any(), any())).thenReturn(false);
        when(validatorService.isPlatformPresent(any())).thenReturn(true);
        when(sirenService.findLatestActiveSiren(any())).thenReturn(Optional.of(createSirenDto(100100100L)));
        when(siretService.findLatestActiveSiret(any())).thenReturn(Optional.of(createSiretDto(100100100L)));
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(routingCodeService.findByRoutingCodeIDAndSiret(any(), any())).thenReturn(Optional.empty());

        when(operationValidatorFactory.getValidator(obj.getOperation())).thenReturn(operationValidatorStrategy);

        validator.validate(obj, 0, dto);

        verify(operationValidatorStrategy).validate(obj, 0, dto);
    }

    // Helper factory methods

    private CreateLigneAnnuaireBodyInformationAdressage createInfo(String siret, String suffix) {
        var info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiret(siret);
        info.setSuffixeAdressage(suffix);
        info.setSiren("123456789");
        info.setMatriculePlateforme("PLT123");
        info.setIdentifiantRoutage(null);
        return info;
    }

    private LigneAnnuaireEtendueBody createLigne(CreateLigneAnnuaireBodyInformationAdressage info, OperationEnum op) {
        var ligne = new LigneAnnuaireEtendueBody();
        ligne.setInformationAdressage(info);
        ligne.setOperation(op);
        var periode = new CreateLigneAnnuaireBodyPeriodeEffet();
        periode.setDateDebutEffet(LocalDate.now().plusDays(1));
        periode.setDateFinEffet(JsonNullable.of(LocalDate.now().plusDays(2)));
        ligne.setPeriodeEffet(periode);
        return ligne;
    }

    private BatchImportContent createBatchImportWithSingleLigne(LigneAnnuaireEtendueBody ligne) {
        var dto = new BatchImportContent();
        dto.setLignesAdressage(List.of(ligne));
        dto.setCodesRoutage(List.of());
        return dto;
    }

    private SirenDTO createSirenDto(Long id) {
        var siren = new SirenDTO();
        siren.setInstanceID(id);
        return siren;
    }

    private SiretDTO createSiretDto(Long sirenId) {
        var siret = new SiretDTO();
        var fkSiretSiren = new SirenDTO();
        fkSiretSiren.setInstanceID(sirenId);
        siret.setFkSiretSiren(fkSiretSiren);
        return siret;
    }
}
