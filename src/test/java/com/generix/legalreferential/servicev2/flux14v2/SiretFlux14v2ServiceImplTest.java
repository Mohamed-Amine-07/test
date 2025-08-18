package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SiretDTO;
import com.generix.legalreferential.dtov2.flux14v2.*;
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
    void putSiret_shouldHandleNullValues() {
        // Given
        SiretPutRequest requestWithNulls = new SiretPutRequest();

        com.generix.legalreferential.dtov2.flux14v2.Siret siret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siret.setValue("70204275500240");
        requestWithNulls.setSiret(siret);

        Denomination denomination = new Denomination();
        denomination.setValue("Test Company");
        requestWithNulls.setDenomination(denomination);

        SiretDTO mockResult = new SiretDTO();
        when(siretService.updateSiretFromFlux14(any(RequestFlux14SiretDTO.class))).thenReturn(mockResult);

        // When
        SiretPutRequest result = siretFlux14v2Service.putSiret(requestWithNulls);

        // Then
        ArgumentCaptor<RequestFlux14SiretDTO> captor = ArgumentCaptor.forClass(RequestFlux14SiretDTO.class);
        verify(siretService).updateSiretFromFlux14(captor.capture());

        RequestFlux14SiretDTO mappedDto = captor.getValue();
        assertThat(mappedDto.getStatut()).isEqualTo(Statut.A); // Default status when null
        assertThat(mappedDto.getTypeEtablissement()).isEqualTo(EstablishmentType.P); // Default establishment type when null
        assertThat(mappedDto.getSiret()).isEqualTo("70204275500240");
        assertThat(mappedDto.getDenomination()).isEqualTo("Test Company");

        assertThat(result).isEqualTo(requestWithNulls);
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
}
