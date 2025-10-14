package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.dtov2.annuaire.AdresseWrite;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.dtov2.request.UpdatePutCodeRoutageBody;
import com.generix.legalreferential.dtov2.response.CodeRoutagePost201Response;
import com.generix.legalreferential.servicev2.IRoutingCodeServiceV2;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class CodeRoutageApiControllerTest {

    @Mock
    IRoutingCodeServiceV2 routingCodeService;

    @InjectMocks
    CodeRoutageApiController controller;

    private CreateCodeRoutageBody sampleCreateBody() {
        CreateCodeRoutageBody body = new CreateCodeRoutageBody();
        body.setIdentifiantRoutage("IDR-123");
        body.setSiret("12345678901234");
        body.setTypeIdentifiantRoutage("0224");
        body.setLibelleCodeRoutage("Libelle");
        body.setEtatAdministratif(EtatAdministratifCodeRoutage.A);
        body.setAdresse(new AdresseWrite());
        return body;
        }

    @Test
    void codeRoutagePost_shouldUpdate_whenExistingInactive_andRequestedActive() {
        // Arrange
        CreateCodeRoutageBody body = sampleCreateBody();
        body.setEtatAdministratif(EtatAdministratifCodeRoutage.A);

        when(routingCodeService.findExistingInfoByIdentifiantRoutageAndSiret(body.getIdentifiantRoutage(), body.getSiret()))
            .thenReturn(Optional.of(new com.generix.legalreferential.dtov2.annuaire.CodeRoutageExistingInfo(123, "I")));

        CodeRoutagePost201Response updated = new CodeRoutagePost201Response();
        updated.setIdInstance(123);
        updated.setIdentifiantRoutage(body.getIdentifiantRoutage());
        updated.setSiret(body.getSiret());
        when(routingCodeService.updateCodeRoutage(anyString(), anyInt(), any(UpdatePutCodeRoutageBody.class), anyList()))
            .thenReturn(updated);

        // Act
        ResponseEntity<CodeRoutagePost201Response> response = controller.codeRoutagePost(body, UUID.randomUUID(), "fr", Collections.emptyList());

        // Assert
        assertEquals(200, response.getStatusCode().value());
        assertEquals(updated, response.getBody());
        verify(routingCodeService, times(1))
            .updateCodeRoutage(anyString(), eq(123), any(UpdatePutCodeRoutageBody.class), anyList());
        verify(routingCodeService, never()).createAnnuaireCodeRoutage(anyString(), any(CreateCodeRoutageBody.class));
        verify(routingCodeService, never()).validateRequestRoutingcode(anyString(), anyString(), anyString(), anyBoolean(), any());
    }

    @Test
    void codeRoutagePost_shouldCreate_whenNoExistingFound() {
        // Arrange
        CreateCodeRoutageBody body = sampleCreateBody();
        when(routingCodeService.findExistingInfoByIdentifiantRoutageAndSiret(body.getIdentifiantRoutage(), body.getSiret()))
            .thenReturn(Optional.empty());

        CodeRoutagePost201Response created = new CodeRoutagePost201Response();
        created.setIdInstance(9876);
        created.setIdentifiantRoutage(body.getIdentifiantRoutage());
        created.setSiret(body.getSiret());
        when(routingCodeService.createAnnuaireCodeRoutage(anyString(), eq(body))).thenReturn(created);

        // Act
        ResponseEntity<CodeRoutagePost201Response> response = controller.codeRoutagePost(body, UUID.randomUUID(), "fr", Collections.emptyList());

        // Assert
        assertEquals(201, response.getStatusCode().value());
        assertEquals(created, response.getBody());
        verify(routingCodeService, times(1))
            .validateRequestRoutingcode(eq(body.getSiret()), eq(body.getTypeIdentifiantRoutage()), eq(body.getIdentifiantRoutage()), eq(false), isNull());
        verify(routingCodeService, times(1)).createAnnuaireCodeRoutage(anyString(), eq(body));
        verify(routingCodeService, never()).updateCodeRoutage(anyString(), anyInt(), any(UpdatePutCodeRoutageBody.class), anyList());
    }

    @Test
    void codeRoutagePost_shouldReturn422_whenExistingActive() {
        // Arrange
        CreateCodeRoutageBody body = sampleCreateBody();
        body.setEtatAdministratif(EtatAdministratifCodeRoutage.A);
        when(routingCodeService.findExistingInfoByIdentifiantRoutageAndSiret(body.getIdentifiantRoutage(), body.getSiret()))
            .thenReturn(Optional.of(new com.generix.legalreferential.dtov2.annuaire.CodeRoutageExistingInfo(123, "A")));

        // Act + Assert
        assertThrows(com.generix.legalreferential.service.error.AnnuaireException.class, () ->
            controller.codeRoutagePost(body, UUID.randomUUID(), "fr", Collections.emptyList())
        );
        verify(routingCodeService, never()).updateCodeRoutage(anyString(), anyInt(), any(UpdatePutCodeRoutageBody.class), anyList());
        verify(routingCodeService, never()).createAnnuaireCodeRoutage(anyString(), any(CreateCodeRoutageBody.class));
    }

    @Test
    void codeRoutagePost_shouldReturn422_whenExistingInactive_andRequestedInactive() {
        // Arrange
        CreateCodeRoutageBody body = sampleCreateBody();
        body.setEtatAdministratif(EtatAdministratifCodeRoutage.F);
        when(routingCodeService.findExistingInfoByIdentifiantRoutageAndSiret(body.getIdentifiantRoutage(), body.getSiret()))
            .thenReturn(Optional.of(new com.generix.legalreferential.dtov2.annuaire.CodeRoutageExistingInfo(123, "I")));

        // Act + Assert
        assertThrows(com.generix.legalreferential.service.error.AnnuaireException.class, () ->
            controller.codeRoutagePost(body, UUID.randomUUID(), "fr", Collections.emptyList())
        );
        verify(routingCodeService, never()).updateCodeRoutage(anyString(), anyInt(), any(UpdatePutCodeRoutageBody.class), anyList());
        verify(routingCodeService, never()).createAnnuaireCodeRoutage(anyString(), any(CreateCodeRoutageBody.class));
    }


}
