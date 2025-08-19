package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.service.dto.custom.flux14.v1.TypeEntiteDestinataireFlux14DTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SirenDTO;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.service.version.SirenService;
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
    private SirenService sirenService;

    @InjectMocks
    private SirenFlux14v2ServiceImpl sirenFlux14v2Service;

    private SirenPutRequest sirenPutRequest;

    @BeforeEach
    void setUp() {
        sirenPutRequest = new SirenPutRequest();
        sirenPutRequest.setIdInstance(120);
        sirenPutRequest.setMotif("C");
        sirenPutRequest.setStatut("A");
        sirenPutRequest.setSiren("702042755");
        sirenPutRequest.setRaisonSociale("Test Company");
        sirenPutRequest.setTypeEntite("P");
        sirenPutRequest.setDiffusible("O");
    }

    @Test
    void putSiren_shouldMapAndCallBusinessLogicCorrectly() throws InvalidFormatException {
        // Given
        when(sirenService.updateSirenFromFlux14(any(RequestFlux14SirenDTO.class))).thenReturn(null);

        // When
        sirenFlux14v2Service.putSiren(sirenPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SirenDTO> captor = ArgumentCaptor.forClass(RequestFlux14SirenDTO.class);
        verify(sirenService).updateSirenFromFlux14(captor.capture());

        RequestFlux14SirenDTO requestDto = captor.getValue();
        assertThat(requestDto.getIdInstance()).isEqualTo(120L);
        assertThat(requestDto.getSiren()).isEqualTo("702042755");
        assertThat(requestDto.getRaisonSociale()).isEqualTo("Test Company");
        assertThat(requestDto.getStatut()).isEqualTo(Statut.A);
        assertThat(requestDto.getTypeEntite()).isEqualTo(TypeEntiteDestinataireFlux14DTO.P);
        assertThat(requestDto.getMotif()).isEqualTo(com.generix.legalreferential.dtov2.enumeration.Motif.C);
    }

    @Test
    void putSiren_shouldHandleNullValues() throws InvalidFormatException {
        // Given
        SirenPutRequest requestWithNulls = new SirenPutRequest();
        requestWithNulls.setSiren("702042755");
        requestWithNulls.setRaisonSociale("Test Company");

        when(sirenService.updateSirenFromFlux14(any(RequestFlux14SirenDTO.class))).thenReturn(null);

        // When
        sirenFlux14v2Service.putSiren(requestWithNulls);

        // Then
        ArgumentCaptor<RequestFlux14SirenDTO> captor = ArgumentCaptor.forClass(RequestFlux14SirenDTO.class);
        verify(sirenService).updateSirenFromFlux14(captor.capture());

        RequestFlux14SirenDTO requestDto = captor.getValue();
        assertThat(requestDto.getIdInstance()).isNull();
        assertThat(requestDto.getSiren()).isEqualTo("702042755");
        assertThat(requestDto.getRaisonSociale()).isEqualTo("Test Company");
        assertThat(requestDto.getStatut()).isEqualTo(Statut.A); // Default status when null
        assertThat(requestDto.getTypeEntite()).isEqualTo(TypeEntiteDestinataireFlux14DTO.P); // Default entity type when null
        assertThat(requestDto.getMotif()).isEqualTo(com.generix.legalreferential.dtov2.enumeration.Motif.C); // Default motif
    }

    @Test
    void putSiren_shouldMapStatutI() throws InvalidFormatException {
        // Given
        sirenPutRequest.setStatut("I");
        when(sirenService.updateSirenFromFlux14(any(RequestFlux14SirenDTO.class))).thenReturn(null);

        // When
        sirenFlux14v2Service.putSiren(sirenPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SirenDTO> captor = ArgumentCaptor.forClass(RequestFlux14SirenDTO.class);
        verify(sirenService).updateSirenFromFlux14(captor.capture());

        RequestFlux14SirenDTO requestDto = captor.getValue();
        assertThat(requestDto.getStatut()).isEqualTo(Statut.I);
    }

    @Test
    void putSiren_shouldMapTypeEntiteA() throws InvalidFormatException {
        // Given
        sirenPutRequest.setTypeEntite("A");
        when(sirenService.updateSirenFromFlux14(any(RequestFlux14SirenDTO.class))).thenReturn(null);

        // When
        sirenFlux14v2Service.putSiren(sirenPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SirenDTO> captor = ArgumentCaptor.forClass(RequestFlux14SirenDTO.class);
        verify(sirenService).updateSirenFromFlux14(captor.capture());

        RequestFlux14SirenDTO requestDto = captor.getValue();
        assertThat(requestDto.getTypeEntite()).isEqualTo(TypeEntiteDestinataireFlux14DTO.A);
    }

    @Test
    void putSiren_shouldThrowExceptionForInvalidStatut() {
        // Given
        sirenPutRequest.setStatut("INVALID");

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Unexpected value 'INVALID'");
    }

    @Test
    void putSiren_shouldThrowExceptionForInvalidTypeEntite() {
        // Given
        sirenPutRequest.setTypeEntite("INVALID");

        // When & Then
        assertThatThrownBy(() -> sirenFlux14v2Service.putSiren(sirenPutRequest))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Unknown typeEntite: INVALID");
    }

    @Test
    void putSiren_shouldHandleCaseInsensitiveMapping() throws InvalidFormatException {
        // Given
        sirenPutRequest.setStatut("a");
        sirenPutRequest.setTypeEntite("p");
        when(sirenService.updateSirenFromFlux14(any(RequestFlux14SirenDTO.class))).thenReturn(null);

        // When
        sirenFlux14v2Service.putSiren(sirenPutRequest);

        // Then
        ArgumentCaptor<RequestFlux14SirenDTO> captor = ArgumentCaptor.forClass(RequestFlux14SirenDTO.class);
        verify(sirenService).updateSirenFromFlux14(captor.capture());

        RequestFlux14SirenDTO requestDto = captor.getValue();
        assertThat(requestDto.getStatut()).isEqualTo(Statut.A);
        assertThat(requestDto.getTypeEntite()).isEqualTo(TypeEntiteDestinataireFlux14DTO.P);
    }
}
