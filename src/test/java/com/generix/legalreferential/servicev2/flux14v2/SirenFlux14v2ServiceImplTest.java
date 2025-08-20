package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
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

        com.generix.legalreferential.domain.Siren entity = new com.generix.legalreferential.domain.Siren();
        entity.setInstanceID(120L);

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);
        when(mapper.toEntity(dto)).thenReturn(entity);
        when(sirenRepository.findById(120L)).thenReturn(Optional.empty());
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

        when(mapper.toDTO(sirenPutRequest)).thenReturn(dto);

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessage("MOTIF_CANNOT_BE_NULL: Le motif ne peut pas être nul");
    }
}
