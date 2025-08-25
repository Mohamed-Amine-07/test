package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.dtov2.flux14v2.TypeEntite;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.servicev2.mapper.SirenFlux14v2Mapper;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.error.AnnuaireException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SirenFlux14v2ServiceImplTest {

    @Mock
    private SirenRepository sirenRepository;

    @Mock
    private SirenFlux14v2Mapper mapper;

    @InjectMocks
    private SirenFlux14v2ServiceImpl sirenFlux14v2Service;

    private SirenPutRequest sirenPutRequest;

    @BeforeEach
    void setUp() {
        sirenPutRequest = new SirenPutRequest();

        // Create wrapper objects
        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        sirenPutRequest.setIdInstance(idInstance);

        com.generix.legalreferential.dtov2.flux14v2.Siren sirenWrapper = new com.generix.legalreferential.dtov2.flux14v2.Siren();
        sirenWrapper.setValue("702042755");
        sirenPutRequest.setSiren(sirenWrapper);

        RaisonSocialeDestinataire raisonSociale = new RaisonSocialeDestinataire();
        raisonSociale.setValue("Test Company");
        sirenPutRequest.setRaisonSociale(raisonSociale);

        // Set enums directly
        sirenPutRequest.setMotif(Motif.C);
        sirenPutRequest.setStatut(Statut.A);
        sirenPutRequest.setTypeEntite(TypeEntite.P);
        sirenPutRequest.setDiffusible(StatutDiffusion.O);
    }

    @Test
    void putSiren_shouldMapAndSaveCorrectly() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.C);
        dto.setSiren("123456789"); // Valid SIREN
        dto.setRaisonSociale("Test Company"); // Valid company name
        dto.setStatut(Statut.A); // Required field
        dto.setTypeEntite(TypeEntite.P); // Required field
        dto.setDiffusible(StatutDiffusion.O); // Required field

        com.generix.legalreferential.domain.Siren entity = new com.generix.legalreferential.domain.Siren();
        entity.setInstanceID(120L);

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);
        when(mapper.toEntity(dto)).thenReturn(entity);

        when(sirenRepository.existsBySirenAndInstanceIdNot("123456789", 120L)).thenReturn(false);
        when(sirenRepository.save(any(com.generix.legalreferential.domain.Siren.class))).thenReturn(entity);

        // When
        sirenFlux14v2Service.putSiren(sirenPutRequest);

        // Then
        verify(mapper).toDTO(sirenPutRequest);
        verify(mapper).toEntity(dto);
        verify(sirenRepository).save(any(com.generix.legalreferential.domain.Siren.class));
    }

    @Test
    void putSiren_shouldHandleDeleteMotif() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.S); // Delete motif
        dto.setSiren("123456789"); // Valid SIREN for validation
        dto.setRaisonSociale("Test Company"); // Valid company name for validation
        dto.setStatut(Statut.A); // Required field
        dto.setTypeEntite(TypeEntite.P); // Required field
        dto.setDiffusible(StatutDiffusion.O); // Required field

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);
        when(sirenRepository.existsById(120L)).thenReturn(true);

        // When
        sirenFlux14v2Service.putSiren(sirenPutRequest);

        // Then
        verify(mapper).toDTO(sirenPutRequest);
        verify(sirenRepository).deleteById(120L);
    }

    @Test
    void putSiren_shouldThrowExceptionForInvalidMotif() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(null); // Invalid motif
        dto.setSiren("123456789"); // Valid SIREN for validation
        dto.setRaisonSociale("Test Company"); // Valid company name for validation

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessage("MOTIF_CANNOT_BE_NULL: Le motif ne peut pas être nul");
    }

    @Test
    void putSiren_shouldThrowExceptionForInvalidSirenFormat() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.C);
        dto.setSiren("12345678A"); // Invalid SIREN with letter
        dto.setRaisonSociale("Test Company");
        dto.setStatut(Statut.A);
        dto.setTypeEntite(TypeEntite.P);
        dto.setDiffusible(StatutDiffusion.O);

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIREN doit contenir uniquement des chiffres");
    }

    @Test
    void putSiren_shouldThrowExceptionForEmptyCompanyName() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.C);
        dto.setSiren("123456789");
        dto.setRaisonSociale("   "); // Empty company name
        dto.setStatut(Statut.A);
        dto.setTypeEntite(TypeEntite.P);
        dto.setDiffusible(StatutDiffusion.O);

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("La raison sociale ne peut pas être vide");
    }

    @Test
    void putSiren_shouldThrowExceptionForDuplicateSirenWithDifferentInstance() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.C);
        dto.setSiren("123456789");
        dto.setRaisonSociale("Test Company");
        dto.setStatut(Statut.A);
        dto.setTypeEntite(TypeEntite.P);
        dto.setDiffusible(StatutDiffusion.O);

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);
        when(sirenRepository.existsBySirenAndInstanceIdNot("123456789", 120L)).thenReturn(true);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIREN '123456789' existe déjà avec un autre identifiant d'instance");
    }

    @Test
    void putSiren_shouldThrowExceptionForMissingStatutInDeleteRequest() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.S); // Delete motif
        dto.setSiren("123456789");
        dto.setRaisonSociale("Test Company");
        // Missing statut - should fail validation

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le statut ne peut pas être nul");
    }

    @Test
    void putSiren_shouldThrowExceptionForMissingTypeEntiteInDeleteRequest() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.S); // Delete motif
        dto.setSiren("123456789");
        dto.setRaisonSociale("Test Company");
        dto.setStatut(Statut.A);
        // Missing typeEntite - should fail validation

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le type d'entité ne peut pas être nul");
    }

    @Test
    void putSiren_shouldThrowExceptionForMissingDiffusibleInDeleteRequest() {
        // Given
        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();
        dto.setIdInstance(120L);
        dto.setMotif(Motif.S); // Delete motif
        dto.setSiren("123456789");
        dto.setRaisonSociale("Test Company");
        dto.setStatut(Statut.A);
        dto.setTypeEntite(TypeEntite.P);
        // Missing diffusible - should fail validation

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le statut de diffusion ne peut pas être nul");
    }
}
