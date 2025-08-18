package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.domain.enumeration.Nature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AddressLineFlux14v2ServiceImplTest {

    @Mock
    private AddressLineService addressLineService;

    @InjectMocks
    private AddressLineFlux14v2ServiceImpl addressLineFlux14v2Service;

    private AddressLinePutRequest addressLinePutRequest;

    @BeforeEach
    void setUp() {
        addressLinePutRequest = new AddressLinePutRequest();

        // Set up IdInstance
        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        addressLinePutRequest.setIdInstance(idInstance);

        // Set up Motif
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.C);

        // Set up Nature
        addressLinePutRequest.setNature(NatureLigneAnnuaire.D);

        // Set up PeriodeEffet
        DatesEffet periodeEffet = new DatesEffet();
        FormatDate dateDebut = new FormatDate();
        dateDebut.setValue(LocalDate.of(2024, 1, 1));
        periodeEffet.setDateDebutEffet(dateDebut);

        FormatDate dateFin = new FormatDate();
        dateFin.setValue(LocalDate.of(2024, 12, 31));
        periodeEffet.setDateFinEffet(dateFin);

        addressLinePutRequest.setPeriodeEffet(periodeEffet);

        // Set up InformationsAdressage
        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage("ADR123456");

        Siren sirenDestinataire = new Siren();
        sirenDestinataire.setValue("702042755");
        informationsAdressage.setSirenDestinataire(sirenDestinataire);

        Siret siretDestinataire = new Siret();
        siretDestinataire.setValue("70204275500012");
        informationsAdressage.setSiretDestinataire(siretDestinataire);

        IdentifiantRoutage identifiantRoutage = new IdentifiantRoutage();
        identifiantRoutage.setValue("ROUTE123");
        informationsAdressage.setIdentifiantRoutageDestinataire(identifiantRoutage);

        informationsAdressage.setSuffixe("SUFFIX01");

        addressLinePutRequest.setInformationsAdressage(informationsAdressage);

        // Set up MatriculePlateforme
        MatriculePlateforme matriculePlateforme = new MatriculePlateforme();
        matriculePlateforme.setValue("0145");
        addressLinePutRequest.setMatriculePlateforme(matriculePlateforme);
    }

    @Test
    void updateAddressLine_shouldMapAndCallBusinessLogicCorrectly() {
        // Given
        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getIdInstance()).isEqualTo(120L);
        assertThat(requestDto.getMotif()).isEqualTo(MotifEtendu.C);
        assertThat(requestDto.getNature()).isEqualTo(Nature.D);
        assertThat(requestDto.getMatriculePlateforme()).isEqualTo("0145");

        // Verify periode effet mapping
        assertThat(requestDto.getPeriodeEffet()).isNotNull();
        assertThat(requestDto.getPeriodeEffet().getDateDebutEffet()).isEqualTo("2024-01-01");
        assertThat(requestDto.getPeriodeEffet().getDateFinEffet()).isEqualTo("2024-12-31");

        // Verify informations adressage mapping
        assertThat(requestDto.getInformationsAdressage()).isNotNull();
        assertThat(requestDto.getInformationsAdressage().getIdentifiantAdressage()).isEqualTo("ADR123456");
        assertThat(requestDto.getInformationsAdressage().getSirenDestinataire()).isEqualTo("702042755");
        assertThat(requestDto.getInformationsAdressage().getSiretDestinataire()).isEqualTo("70204275500012");
        assertThat(requestDto.getInformationsAdressage().getIdentifiantRoutageDestinataire()).isEqualTo("ROUTE123");
        assertThat(requestDto.getInformationsAdressage().getSuffixe()).isEqualTo("SUFFIX01");
    }

    @Test
    void updateAddressLine_shouldHandleNullValues() {
        // Given
        AddressLinePutRequest requestWithNulls = new AddressLinePutRequest();
        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        requestWithNulls.setIdInstance(idInstance);

        // Set minimal required fields
        requestWithNulls.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.C);
        requestWithNulls.setNature(NatureLigneAnnuaire.D);

        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage("ADR123456");
        Siren sirenDestinataire = new Siren();
        sirenDestinataire.setValue("702042755");
        informationsAdressage.setSirenDestinataire(sirenDestinataire);
        requestWithNulls.setInformationsAdressage(informationsAdressage);

        MatriculePlateforme matriculePlateforme = new MatriculePlateforme();
        matriculePlateforme.setValue("0145");
        requestWithNulls.setMatriculePlateforme(matriculePlateforme);

        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(requestWithNulls);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getIdInstance()).isEqualTo(120L);
        assertThat(requestDto.getMotif()).isEqualTo(MotifEtendu.C);
        assertThat(requestDto.getNature()).isEqualTo(Nature.D);
        assertThat(requestDto.getMatriculePlateforme()).isEqualTo("0145");
        assertThat(requestDto.getPeriodeEffet()).isNull(); // Should handle null periode effet
        assertThat(requestDto.getInformationsAdressage()).isNotNull();
        assertThat(requestDto.getInformationsAdressage().getIdentifiantAdressage()).isEqualTo("ADR123456");
    }

    @Test
    void updateAddressLine_shouldMapMotifV() {
        // Given
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.V);
        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getMotif()).isEqualTo(MotifEtendu.V);
    }

    @Test
    void updateAddressLine_shouldMapNatureM() {
        // Given
        addressLinePutRequest.setNature(NatureLigneAnnuaire.M);
        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getNature()).isEqualTo(Nature.M);
    }

    @Test
    void updateAddressLine_shouldMapMotifP() {
        // Given
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.P);
        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getMotif()).isEqualTo(MotifEtendu.P);
    }

    @Test
    void updateAddressLine_shouldMapMotifS() {
        // Given
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.S);
        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getMotif()).isEqualTo(MotifEtendu.S);
    }

    @Test
    void updateAddressLine_shouldMapMotifN() {
        // Given
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.N);
        when(addressLineService.updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class))).thenReturn(null);

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        ArgumentCaptor<RequestFlux14AdresseLigneDTO> captor = ArgumentCaptor.forClass(RequestFlux14AdresseLigneDTO.class);
        verify(addressLineService).updateAdressLigneFromFlux14(captor.capture());

        RequestFlux14AdresseLigneDTO requestDto = captor.getValue();
        assertThat(requestDto.getMotif()).isEqualTo(MotifEtendu.N);
    }
}
