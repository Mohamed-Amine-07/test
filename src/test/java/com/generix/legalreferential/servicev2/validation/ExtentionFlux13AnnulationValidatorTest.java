package com.generix.legalreferential.servicev2.validation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyPeriodeEffet;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExtentionFlux13AnnulationValidatorTest {

    @Mock
    private AddressLineService addressLineService;

    @Mock
    private IGenericValidator validatorService;

    @InjectMocks
    private ExtentionFlux13AnnulationValidator validator;

    private LigneAnnuaireEtendueBody ligne;
    private CreateLigneAnnuaireBodyInformationAdressage info;
    private CreateLigneAnnuaireBodyPeriodeEffet periodeEffet;
    private AddressLineDTO addressLineDTO;

    @BeforeEach
    void setUp() {
        info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiren("123456789");
        info.setSiret("98765432100010");
        info.setIdentifiantRoutage("ROUTAGE-123");
        info.setSuffixeAdressage("001");

        periodeEffet = new CreateLigneAnnuaireBodyPeriodeEffet();
        periodeEffet.setDateDebutEffet(LocalDate.now().plusDays(1)); // default valid

        ligne = new LigneAnnuaireEtendueBody();
        ligne.setInformationAdressage(info);
        ligne.setPeriodeEffet(periodeEffet);

        addressLineDTO = new AddressLineDTO();
        addressLineDTO.setEffectBeginDate(periodeEffet.getDateDebutEffet());
    }

    @Test
    void shouldThrowException_WhenAddressLineDoesNotExist() {
        when(addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(any(), any(), any(), any(), any())).thenReturn(
            Optional.empty()
        );

        validator.validate(ligne, 0, new BatchImportContent());

        boolean addressLineNotFound = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(f -> "ADDRESS_LINE_NOT_EXIST_FOR_ANNULATION".equals(f.title()) && f.field().matches("lignesAdressage\\[\\d+\\]"));

        Assertions.assertTrue(addressLineNotFound);
    }

    @Test
    void shouldThrowException_WhenDeletionIsNotAllowed_DueToPastStartDate() {
        addressLineDTO.setEffectBeginDate(LocalDate.now().minusDays(10)); // in the past

        when(addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(any(), any(), any(), any(), any())).thenReturn(
            Optional.of(addressLineDTO)
        );

        when(validatorService.isAbleToDeleteAddressLine(any())).thenReturn(false);

        validator.validate(ligne, 0, new BatchImportContent());

        boolean deletionNotAllowed = Flux13AlertException.getAlerts()
            .stream()
            .anyMatch(
                f ->
                    "CANNOT_DELETE_ADDRESS_LINE_WITH_PAST_START_DATE".equals(f.title()) &&
                    f.field().matches("lignesAdressage\\[\\d+\\].periodeEffet.dateDebutEffet")
            );

        Assertions.assertTrue(deletionNotAllowed);
    }

    @Test
    void shouldPassValidation_WhenLineExistsAndCanBeDeleted() {
        when(addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(any(), any(), any(), any(), any())).thenReturn(
            Optional.of(addressLineDTO)
        );

        when(validatorService.isAbleToDeleteAddressLine(any())).thenReturn(true);

        assertDoesNotThrow(() -> validator.validate(ligne, 0, new BatchImportContent()));
    }
}
