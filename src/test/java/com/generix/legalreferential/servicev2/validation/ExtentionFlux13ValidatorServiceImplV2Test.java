package com.generix.legalreferential.servicev2.validation;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.zalando.problem.StatusType;

@ExtendWith(MockitoExtension.class)
class ExtentionFlux13ValidatorServiceImplV2Test {

    @Mock
    private ExtentionFlux13RoutingCodeValidator routingCodeValidator;

    @Mock
    private ExtentionFlux13AddressLineValidator addressLineValidator;

    @InjectMocks
    private ExtentionFlux13ValidatorImpl service;

    @Test
    void testValidateAnnuaireActualisationRequestDTO_WithNullDto_ShouldThrowException() {
        AnnuaireException exception = assertThrows(AnnuaireException.class, () -> service.validateAnnuaireActualisationRequestDTO(null));
        Assertions.assertNotNull(exception.getStatus());
        Assertions.assertEquals(400, exception.getStatus().getStatusCode());
        Assertions.assertTrue(
            exception
                .getMessage()
                .contains(
                    "Le corps de la requête doit contenir soit des lignes d’adressage avec des codes de routage, soit uniquement des codes de routage, soit uniquement des lignes d’adressage."
                )
        );
    }

    @Test
    void testValidateAnnuaireActualisationRequestDTO_WithEmptyDto_ShouldThrowException() {
        BatchImportContent dto = new BatchImportContent(Collections.emptyList(), Collections.emptyList());

        AnnuaireException exception = assertThrows(AnnuaireException.class, () -> service.validateAnnuaireActualisationRequestDTO(dto));
        Assertions.assertNotNull(exception.getStatus());
        Assertions.assertEquals(400, exception.getStatus().getStatusCode());
        Assertions.assertTrue(
            exception
                .getMessage()
                .contains(
                    "Le corps de la requête doit contenir soit des lignes d’adressage avec des codes de routage, soit uniquement des codes de routage, soit uniquement des lignes d’adressage."
                )
        );
    }

    @Test
    void testValidateAnnuaireActualisationRequestDTO_WithRoutingCodes_ShouldCallRoutingCodeValidator() {
        CreateCodeRoutageBody routingCode = new CreateCodeRoutageBody();
        List<CreateCodeRoutageBody> codes = List.of(routingCode);
        BatchImportContent dto = new BatchImportContent(codes, Collections.emptyList());

        service.validateAnnuaireActualisationRequestDTO(dto);

        verify(routingCodeValidator, times(1)).validate(routingCode, 0, codes);
        verifyNoInteractions(addressLineValidator);
    }

    @Test
    void testValidateAnnuaireActualisationRequestDTO_WithAddressLines_ShouldCallAddressLineValidator() {
        LigneAnnuaireEtendueBody addressLine = new LigneAnnuaireEtendueBody();
        List<LigneAnnuaireEtendueBody> lines = List.of(addressLine);
        BatchImportContent dto = new BatchImportContent(Collections.emptyList(), lines);

        service.validateAnnuaireActualisationRequestDTO(dto);

        verify(addressLineValidator, times(1)).validate(addressLine, 0, dto);
        verifyNoInteractions(routingCodeValidator);
    }

    @Test
    void testValidateAnnuaireActualisationRequestDTO_WithBothRoutingCodesAndAddressLines_ShouldCallBothValidators() {
        CreateCodeRoutageBody routingCode = new CreateCodeRoutageBody();
        LigneAnnuaireEtendueBody addressLine = new LigneAnnuaireEtendueBody();
        List<CreateCodeRoutageBody> codes = List.of(routingCode);
        List<LigneAnnuaireEtendueBody> lines = List.of(addressLine);
        BatchImportContent dto = new BatchImportContent(codes, lines);

        service.validateAnnuaireActualisationRequestDTO(dto);

        verify(routingCodeValidator, times(1)).validate(routingCode, 0, codes);
        verify(addressLineValidator, times(1)).validate(addressLine, 0, dto);
    }
}
