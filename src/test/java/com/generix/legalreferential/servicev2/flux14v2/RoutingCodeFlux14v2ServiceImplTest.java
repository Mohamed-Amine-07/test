package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.RoutingCodeService;
import com.generix.legalreferential.servicev2.flux14v2.mapper.RoutingCodeFlux14MapperV2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoutingCodeFlux14v2ServiceImplTest {

    @Mock
    private RoutingCodeService routingCodeService;

    @Mock
    private RoutingCodeFlux14MapperV2 routingCodeFlux14v2Mapper;

    @InjectMocks
    private RoutingCodeFlux14v2ServiceImpl routingCodeFlux14v2Service;

    private RoutingCodePutRequest routingCodePutRequest;

    @BeforeEach
    void setUp() {
        routingCodePutRequest = new RoutingCodePutRequest();

        // Set up valid request with all mandatory fields
        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        routingCodePutRequest.setIdInstance(idInstance);

        Siret siret = new Siret();
        siret.setValue("70204275500240");
        routingCodePutRequest.setSiret(siret);

        IdentifiantRoutage identifiantRoutage = new IdentifiantRoutage();
        identifiantRoutage.setValue("75001");
        routingCodePutRequest.setIdentifiantRoutage(identifiantRoutage);

        LibelleCodeRoutage libelleCodeRoutage = new LibelleCodeRoutage();
        libelleCodeRoutage.setValue("PARIS 01");
        routingCodePutRequest.setLibelleCodeRoutage(libelleCodeRoutage);

        // Set enums directly
        routingCodePutRequest.setMotif(Motif.C);
        routingCodePutRequest.setStatut(Statut.A);
    }

    @Test
    void updateRoutingCode_shouldProcessSuccessfully() {
        // Given
        RoutingCodeDTO mockResult = new RoutingCodeDTO();
        RequestFlux14RoutingCodeDTO mappedRequest = new RequestFlux14RoutingCodeDTO();

        when(routingCodeFlux14v2Mapper.toV1DTO(routingCodePutRequest)).thenReturn(mappedRequest);
        when(routingCodeService.updateRoutingCodeFromFlux14(mappedRequest)).thenReturn(mockResult);

        // When
        routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest);

        // Then
        verify(routingCodeFlux14v2Mapper).toV1DTO(routingCodePutRequest);
        verify(routingCodeService).updateRoutingCodeFromFlux14(mappedRequest);
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForNullIdentifiantRoutage() {
        // Given
        routingCodePutRequest.setIdentifiantRoutage(null);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("L'identifiant de routage ne peut pas être nul");
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForEmptyIdentifiantRoutage() {
        // Given
        IdentifiantRoutage emptyCode = new IdentifiantRoutage();
        emptyCode.setValue("   "); // Empty value
        routingCodePutRequest.setIdentifiantRoutage(emptyCode);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("L'identifiant de routage ne peut pas être vide");
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForNullLibelleCodeRoutage() {
        // Given
        routingCodePutRequest.setLibelleCodeRoutage(null);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le libellé du code de routage ne peut pas être nul");
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForEmptyLibelleCodeRoutage() {
        // Given
        LibelleCodeRoutage emptyLibelle = new LibelleCodeRoutage();
        emptyLibelle.setValue("   "); // Empty value
        routingCodePutRequest.setLibelleCodeRoutage(emptyLibelle);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le libellé du code de routage ne peut pas être vide");
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForNullSiret() {
        // Given
        routingCodePutRequest.setSiret(null);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIRET ne peut pas être nul");
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForInvalidSiretFormat() {
        // Given
        Siret invalidSiret = new Siret();
        invalidSiret.setValue("7020427550024A"); // Contains letter
        routingCodePutRequest.setSiret(invalidSiret);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIRET doit contenir uniquement des chiffres");
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForNullStatut() {
        // Given
        routingCodePutRequest.setStatut(null);

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le statut ne peut pas être nul");
    }

    @Test
    void updateRoutingCode_shouldValidateAllFieldsForDeleteRequest() {
        // Given - Delete request with all mandatory fields
        routingCodePutRequest.setMotif(Motif.S); // Delete motif
        RequestFlux14RoutingCodeDTO mappedRequest = new RequestFlux14RoutingCodeDTO();

        when(routingCodeFlux14v2Mapper.toV1DTO(routingCodePutRequest)).thenReturn(mappedRequest);
        when(routingCodeService.updateRoutingCodeFromFlux14(mappedRequest)).thenReturn(null); // Delete returns null

        // When
        routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest);

        // Then
        verify(routingCodeFlux14v2Mapper).toV1DTO(routingCodePutRequest);
        verify(routingCodeService).updateRoutingCodeFromFlux14(mappedRequest);
    }

    @Test
    void updateRoutingCode_shouldThrowExceptionForMissingFieldsInDeleteRequest() {
        // Given - Delete request missing statut field
        routingCodePutRequest.setMotif(Motif.S); // Delete motif
        routingCodePutRequest.setStatut(null); // Missing required field

        // When & Then
        assertThatThrownBy(() -> routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le statut ne peut pas être nul");
    }

    @Test
    void updateRoutingCode_shouldHandleInvalidAddressFieldsGracefully() {
        // Given - Request with invalid address fields that should be ignored for Flux 14
        Adresse invalidAddress = new Adresse();
        invalidAddress.setLigneAdresse1("Valid address line 1");
        invalidAddress.setLigneAdresse2("A".repeat(300)); // Exceeds 255 character limit
        invalidAddress.setCodePostal("/"); // Invalid postal code (contains non-digit)
        invalidAddress.setLocalite("Valid city");
        invalidAddress.setCodePays("F"); // Invalid country code (not 2 characters)
        routingCodePutRequest.setAdresse(invalidAddress);

        RoutingCodeDTO mockResult = new RoutingCodeDTO();
        RequestFlux14RoutingCodeDTO mappedRequest = new RequestFlux14RoutingCodeDTO();

        when(routingCodeFlux14v2Mapper.toV1DTO(routingCodePutRequest)).thenReturn(mappedRequest);
        when(routingCodeService.updateRoutingCodeFromFlux14(mappedRequest)).thenReturn(mockResult);

        // When
        routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest);

        // Then
        verify(routingCodeFlux14v2Mapper).toV1DTO(routingCodePutRequest);
        verify(routingCodeService).updateRoutingCodeFromFlux14(mappedRequest);
        // The request should succeed even with invalid address fields
    }

    @Test
    void updateRoutingCode_shouldHandleValidAddressFields() {
        // Given - Request with valid address fields
        Adresse validAddress = new Adresse();
        validAddress.setLigneAdresse1("123 Main Street");
        validAddress.setLigneAdresse2("Apt 4B");
        validAddress.setCodePostal("75001");
        validAddress.setLocalite("Paris");
        validAddress.setCodePays("FR");
        routingCodePutRequest.setAdresse(validAddress);

        RoutingCodeDTO mockResult = new RoutingCodeDTO();
        RequestFlux14RoutingCodeDTO mappedRequest = new RequestFlux14RoutingCodeDTO();

        when(routingCodeFlux14v2Mapper.toV1DTO(routingCodePutRequest)).thenReturn(mappedRequest);
        when(routingCodeService.updateRoutingCodeFromFlux14(mappedRequest)).thenReturn(mockResult);

        // When
        routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest);

        // Then
        verify(routingCodeFlux14v2Mapper).toV1DTO(routingCodePutRequest);
        verify(routingCodeService).updateRoutingCodeFromFlux14(mappedRequest);
    }

    @Test
    void updateRoutingCode_shouldHandleNullAddress() {
        // Given - Request with null address
        routingCodePutRequest.setAdresse(null);

        RoutingCodeDTO mockResult = new RoutingCodeDTO();
        RequestFlux14RoutingCodeDTO mappedRequest = new RequestFlux14RoutingCodeDTO();

        when(routingCodeFlux14v2Mapper.toV1DTO(routingCodePutRequest)).thenReturn(mappedRequest);
        when(routingCodeService.updateRoutingCodeFromFlux14(mappedRequest)).thenReturn(mockResult);

        // When
        routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest);

        // Then
        verify(routingCodeFlux14v2Mapper).toV1DTO(routingCodePutRequest);
        verify(routingCodeService).updateRoutingCodeFromFlux14(mappedRequest);
    }
}
