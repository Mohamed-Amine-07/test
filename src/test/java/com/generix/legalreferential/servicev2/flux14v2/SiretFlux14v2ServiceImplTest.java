package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.SiretService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SiretFlux14v2ServiceImplTest {

    @Mock
    private SiretService siretService;

    @InjectMocks
    private SiretFlux14v2ServiceImpl siretFlux14v2Service;

    private SiretPutRequest siretPutRequest;

    @BeforeEach
    void setUp() {
        siretPutRequest = new SiretPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        siretPutRequest.setIdInstance(idInstance);

        siretPutRequest.setMotif(Motif.C);
        siretPutRequest.setStatut(Statut.A);

        com.generix.legalreferential.dtov2.flux14v2.Siret siret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siret.setValue("70204275500240");
        siretPutRequest.setSiret(siret);

        siretPutRequest.setTypeEtablissement(TypeEtablissement.P);

        Denomination denomination = new Denomination();
        denomination.setValue("Test Company");
        siretPutRequest.setDenomination(denomination);

        siretPutRequest.setDiffusible(Diffusible.O);
    }

    @Test
    void putSiret_shouldMapAndProcessCorrectly() {
        // Given
        SiretDTO mockResult = new SiretDTO();
        mockResult.setInstanceID(120L);
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getIdInstance()).isEqualTo(120L);
        assertThat(mappedDto.getMotif()).isEqualTo(Motif.C);
        assertThat(mappedDto.getStatut()).isEqualTo(Statut.A);
        assertThat(mappedDto.getSiret()).isEqualTo("70204275500240");
        assertThat(mappedDto.getTypeEtablissement()).isEqualTo(EstablishmentType.P);
        assertThat(mappedDto.getDenomination()).isEqualTo("Test Company");

        // Should return the original request for successful operations
        assertThat(result).isEqualTo(siretPutRequest);
    }

    @Test
    void putSiret_shouldHandleOptionalFields() {
        // Given - Request with all mandatory fields but no optional fields (address, B2G data)
        SiretPutRequest requestWithoutOptionals = new SiretPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        requestWithoutOptionals.setIdInstance(idInstance);

        requestWithoutOptionals.setMotif(Motif.C);
        requestWithoutOptionals.setStatut(Statut.A);

        com.generix.legalreferential.dtov2.flux14v2.Siret siret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siret.setValue("70204275500240");
        requestWithoutOptionals.setSiret(siret);

        requestWithoutOptionals.setTypeEtablissement(TypeEtablissement.P);

        Denomination denomination = new Denomination();
        denomination.setValue("Test Company");
        requestWithoutOptionals.setDenomination(denomination);

        requestWithoutOptionals.setDiffusible(Diffusible.O);

        // Note: address and donneesB2gComplementaires are NOT set (optional)

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(requestWithoutOptionals);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getStatut()).isEqualTo(Statut.A);
        assertThat(mappedDto.getTypeEtablissement()).isEqualTo(EstablishmentType.P);
        assertThat(mappedDto.getSiret()).isEqualTo("70204275500240");
        assertThat(mappedDto.getDenomination()).isEqualTo("Test Company");

        assertThat(result).isEqualTo(requestWithoutOptionals);
    }

    @Test
    void putSiret_shouldReturnNullForDeletion() {
        // Given
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(null);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        assertThat(result).isNull(); // Should return null for deletion operations
    }

    @Test
    void putSiret_shouldMapStatutI() {
        // Given
        siretPutRequest.setStatut(Statut.I);
        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getStatut()).isEqualTo(Statut.I);
    }

    @Test
    void putSiret_shouldMapTypeEtablissementS() {
        // Given
        siretPutRequest.setTypeEtablissement(TypeEtablissement.S);
        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getTypeEtablissement()).isEqualTo(EstablishmentType.S);
    }

    @Test
    void putSiret_shouldMapMotifP() {
        // Given
        siretPutRequest.setMotif(Motif.P);
        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getMotif()).isEqualTo(Motif.P);
    }

    @Test
    void putSiret_shouldMapMotifS() {
        // Given
        siretPutRequest.setMotif(Motif.S);
        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getMotif()).isEqualTo(Motif.S);
    }

    @Test
    void putSiret_shouldSetDefaultB2gValuesWhenNotProvided() {
        // Given - Request without donneesB2gComplementaires
        SiretPutRequest requestWithoutB2g = new SiretPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(121);
        requestWithoutB2g.setIdInstance(idInstance);

        requestWithoutB2g.setMotif(Motif.C);
        requestWithoutB2g.setStatut(Statut.A);

        com.generix.legalreferential.dtov2.flux14v2.Siret siret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siret.setValue("70204275500241");
        requestWithoutB2g.setSiret(siret);

        requestWithoutB2g.setTypeEtablissement(TypeEtablissement.P);

        Denomination denomination = new Denomination();
        denomination.setValue("Entreprise Test");
        requestWithoutB2g.setDenomination(denomination);

        requestWithoutB2g.setDiffusible(com.generix.legalreferential.dtov2.flux14v2.Diffusible.O);

        // Note: donneesB2gComplementaires is NOT set (null)

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        siretFlux14v2Service.putSiret(requestWithoutB2g);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();

        // Verify that default B2G values are set to false
        assertThat(mappedDto.getDonneesB2gComplementaires()).isNotNull();
        assertThat(mappedDto.getDonneesB2gComplementaires().getGestionEngagementJuridique()).isFalse();
        assertThat(mappedDto.getDonneesB2gComplementaires().getGestionCodeService()).isFalse();
        assertThat(mappedDto.getDonneesB2gComplementaires().getGestionEngagementJuridiqueOuService()).isFalse();
        assertThat(mappedDto.getDonneesB2gComplementaires().getMoa()).isFalse();
        assertThat(mappedDto.getDonneesB2gComplementaires().getMoaUniquement()).isFalse();
        assertThat(mappedDto.getDonneesB2gComplementaires().getGestionStatutMiseEnPaiement()).isFalse();
    }

    // ========== ADDRESS VALIDATION TESTS ==========

    @Test
    void putSiret_shouldThrowExceptionForInvalidSiretLength() {
        // Given
        com.generix.legalreferential.dtov2.flux14v2.Siret invalidSiret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        invalidSiret.setValue("123456789"); // Too short
        siretPutRequest.setSiret(invalidSiret);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIRET doit contenir exactement 14 chiffres");
    }

    @Test
    void putSiret_shouldThrowExceptionForInvalidSiretFormat() {
        // Given
        com.generix.legalreferential.dtov2.flux14v2.Siret invalidSiret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        invalidSiret.setValue("7020427550024A"); // Contains letter
        siretPutRequest.setSiret(invalidSiret);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIRET doit contenir uniquement des chiffres");
    }

    @Test
    void putSiret_shouldThrowExceptionForNullDenomination() {
        // Given
        siretPutRequest.setDenomination(null);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("La dénomination ne peut pas être nulle");
    }

    @Test
    void putSiret_shouldThrowExceptionForEmptyDenomination() {
        // Given
        Denomination emptyDenomination = new Denomination();
        emptyDenomination.setValue("   "); // Empty value
        siretPutRequest.setDenomination(emptyDenomination);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("La dénomination ne peut pas être vide");
    }

    @Test
    void putSiret_shouldThrowExceptionForNullStatut() {
        // Given
        siretPutRequest.setStatut(null);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le statut ne peut pas être nul");
    }

    @Test
    void putSiret_shouldThrowExceptionForNullTypeEtablissement() {
        // Given
        siretPutRequest.setTypeEtablissement(null);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le type d'établissement ne peut pas être nul");
    }

    @Test
    void putSiret_shouldThrowExceptionForNullDiffusible() {
        // Given
        siretPutRequest.setDiffusible(null);

        // When & Then
        assertThatThrownBy(() -> siretFlux14v2Service.putSiret(siretPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le statut de diffusion ne peut pas être nul");
    }

    @Test
    void putSiret_shouldValidateAllFieldsForDeleteRequest() {
        // Given - Delete request with all mandatory fields
        siretPutRequest.setMotif(Motif.S); // Delete motif
        SiretDTO mockResult = null; // Delete returns null
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        verify(siretService).updateSiretFromFlux14(any(RequestFlux14SiretDTO.class));
        assertThat(result).isNull(); // Delete returns null
    }

    @Test
    void putSiret_shouldHandleInvalidAddressFieldsGracefully2() {
        // Given - Request with invalid address fields that should be ignored for Flux 14
        Adresse invalidAddress = new Adresse();
        invalidAddress.setLigneAdresse1("Valid address line 1");
        invalidAddress.setLigneAdresse2("A".repeat(300)); // Exceeds 255 character limit
        invalidAddress.setCodePostal("/"); // Invalid postal code (contains non-digit)
        invalidAddress.setLocalite("Valid city");
        invalidAddress.setCodePays("F"); // Invalid country code (not 2 characters)
        siretPutRequest.setAdresse(invalidAddress);

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();

        // Valid address fields should be preserved
        assertThat(mappedDto.getAdresse().getLigneAdresse1()).isEqualTo("Valid address line 1");
        assertThat(mappedDto.getAdresse().getLocalite()).isEqualTo("Valid city");

        // Invalid address fields should be null (ignored)
        assertThat(mappedDto.getAdresse().getLigneAdresse2()).isNull(); // Exceeded length limit
        assertThat(mappedDto.getAdresse().getCodePostal()).isNull(); // Invalid format
        assertThat(mappedDto.getAdresse().getCodePays()).isNull(); // Invalid length

        assertThat(result).isEqualTo(siretPutRequest);
    }

    @Test
    void putSiret_shouldHandleValidAddressFields() {
        // Given - Request with valid address fields
        Adresse validAddress = new Adresse();
        validAddress.setLigneAdresse1("123 Main Street");
        validAddress.setLigneAdresse2("Apt 4B");
        validAddress.setCodePostal("75001");
        validAddress.setLocalite("Paris");
        validAddress.setCodePays("FR");
        siretPutRequest.setAdresse(validAddress);

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();

        // All valid address fields should be preserved
        assertThat(mappedDto.getAdresse().getLigneAdresse1()).isEqualTo("123 Main Street");
        assertThat(mappedDto.getAdresse().getLigneAdresse2()).isEqualTo("Apt 4B");
        assertThat(mappedDto.getAdresse().getCodePostal()).isEqualTo("75001");
        assertThat(mappedDto.getAdresse().getLocalite()).isEqualTo("Paris");
        assertThat(mappedDto.getAdresse().getCodePays()).isEqualTo("FR");

        assertThat(result).isEqualTo(siretPutRequest);
    }

    @Test
    void putSiret_shouldHandleNullAddress() {
        // Given - Request with null address
        siretPutRequest.setAdresse(null);

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();

        // Address should be null
        assertThat(mappedDto.getAdresse()).isNull();

        assertThat(result).isEqualTo(siretPutRequest);
    }

    @Test
    void putSiret_shouldHandleInvalidAddressFieldsGracefully() {
        // Given - Request with invalid address fields that should be ignored for Flux 14
        Adresse invalidAddress = new Adresse();
        invalidAddress.setLigneAdresse1("Valid address line 1");
        invalidAddress.setLigneAdresse2("A".repeat(300)); // Exceeds 255 character limit
        invalidAddress.setCodePostal("/"); // Invalid postal code (contains non-digit)
        invalidAddress.setLocalite("Valid city");
        invalidAddress.setCodePays("F"); // Invalid country code (not 2 characters)
        siretPutRequest.setAdresse(invalidAddress);

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();

        // Valid address fields should be preserved
        assertThat(mappedDto.getAdresse().getLigneAdresse1()).isEqualTo("Valid address line 1");
        assertThat(mappedDto.getAdresse().getLocalite()).isEqualTo("Valid city");

        // Invalid address fields should be null (ignored)
        assertThat(mappedDto.getAdresse().getLigneAdresse2()).isNull(); // Exceeded length limit
        assertThat(mappedDto.getAdresse().getCodePostal()).isNull(); // Invalid format
        assertThat(mappedDto.getAdresse().getCodePays()).isNull(); // Invalid length

        assertThat(result).isEqualTo(siretPutRequest);
    }
}
