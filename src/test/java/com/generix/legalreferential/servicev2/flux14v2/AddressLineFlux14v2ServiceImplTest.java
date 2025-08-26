package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.generix.legalreferential.service.error.AnnuaireException;

import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.dtov2.flux14v2.AddressLinePutRequest;
import com.generix.legalreferential.dtov2.flux14v2.DatesEffet;
import com.generix.legalreferential.dtov2.flux14v2.InformationsAdressage;
import com.generix.legalreferential.dtov2.flux14v2.NatureLigneAnnuaire;
import com.generix.legalreferential.dtov2.flux14v2.Siren;
import com.generix.legalreferential.dtov2.flux14v2.Siret;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.version.AddressLineService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
        addressLinePutRequest.setIdInstance(120);

        // Set up Motif
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.C);

        // Set up Nature
        addressLinePutRequest.setNature(NatureLigneAnnuaire.D);

        // Set up PeriodeEffet
        DatesEffet periodeEffet = new DatesEffet();
        periodeEffet.setDateDebutEffet("2024-01-01");
        periodeEffet.setDateFinEffet("2024-12-31");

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

        informationsAdressage.setIdentifiantRoutageDestinataire("ROUTE123");

        informationsAdressage.setSuffixe("SUFFIX01");

        addressLinePutRequest.setInformationsAdressage(informationsAdressage);

        // Set up MatriculePlateforme
        addressLinePutRequest.setMatriculePlateforme("0145");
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
        requestWithNulls.setIdInstance(120);

        requestWithNulls.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.C);
        requestWithNulls.setNature(NatureLigneAnnuaire.D);

        // Set mandatory periode effet
        DatesEffet periodeEffet = new DatesEffet();
        periodeEffet.setDateDebutEffet("2024-01-01");
        requestWithNulls.setPeriodeEffet(periodeEffet);

        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage("ADR123456");
        Siren sirenDestinataire = new Siren();
        sirenDestinataire.setValue("702042755");
        informationsAdressage.setSirenDestinataire(sirenDestinataire);
        requestWithNulls.setInformationsAdressage(informationsAdressage);

        requestWithNulls.setMatriculePlateforme("0145");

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
        assertThat(requestDto.getPeriodeEffet()).isNotNull(); // Should have periode effet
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

    // ========== VALIDATION TESTS ==========

    @Test
    void updateAddressLine_shouldThrowExceptionForNullMotif() {
        // Given
        addressLinePutRequest.setMotif(null);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le motif ne peut pas être nul");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullNature() {
        // Given
        addressLinePutRequest.setNature(null);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("La nature ne peut pas être nulle");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullPeriodeEffet() {
        // Given
        addressLinePutRequest.setPeriodeEffet(null);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("La période d'effet ne peut pas être nulle");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullInformationsAdressage() {
        // Given
        addressLinePutRequest.setInformationsAdressage(null);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Les informations d'adressage ne peuvent pas être nulles");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullMatriculePlateforme() {
        // Given
        addressLinePutRequest.setMatriculePlateforme(null);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le matricule plateforme ne peut pas être nul");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForEmptyMatriculePlateforme() {
        // Given
        addressLinePutRequest.setMatriculePlateforme("   "); // Empty value

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le matricule plateforme ne peut pas être vide");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullIdentifiantAdressage() {
        // Given
        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage(null);
        // Still need SIREN destinataire for validation
        Siren sirenDestinataire = new Siren();
        sirenDestinataire.setValue("702042755");
        informationsAdressage.setSirenDestinataire(sirenDestinataire);
        addressLinePutRequest.setInformationsAdressage(informationsAdressage);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("L'identifiant d'adressage ne peut pas être nul");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForEmptyIdentifiantAdressage() {
        // Given
        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage("   "); // Empty value
        // Still need SIREN destinataire for validation
        Siren sirenDestinataire = new Siren();
        sirenDestinataire.setValue("702042755");
        informationsAdressage.setSirenDestinataire(sirenDestinataire);
        addressLinePutRequest.setInformationsAdressage(informationsAdressage);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("L'identifiant d'adressage ne peut pas être vide");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullSirenDestinataire() {
        // Given
        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage("ADR123456");
        informationsAdressage.setSirenDestinataire(null); // Missing required field
        addressLinePutRequest.setInformationsAdressage(informationsAdressage);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIREN destinataire ne peut pas être nul");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForInvalidSirenDestinataireFormat() {
        // Given
        InformationsAdressage informationsAdressage = new InformationsAdressage();
        informationsAdressage.setIdentifiantAdressage("ADR123456");
        Siren invalidSiren = new Siren();
        invalidSiren.setValue("70204275A"); // Contains letter
        informationsAdressage.setSirenDestinataire(invalidSiren);
        addressLinePutRequest.setInformationsAdressage(informationsAdressage);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIREN destinataire doit contenir uniquement des chiffres");
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForNullDateDebutEffet() {
        // Given
        DatesEffet periodeEffet = new DatesEffet();
        periodeEffet.setDateDebutEffet(null);
        addressLinePutRequest.setPeriodeEffet(periodeEffet);

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("La date de début d'effet ne peut pas être nulle");
    }

    @Test
    void updateAddressLine_shouldValidateAllFieldsForDeleteRequest() {
        // Given - Delete request with all mandatory fields
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.S); // Delete motif

        // When
        addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);

        // Then
        verify(addressLineService).updateAdressLigneFromFlux14(any(RequestFlux14AdresseLigneDTO.class));
    }

    @Test
    void updateAddressLine_shouldThrowExceptionForMissingFieldsInDeleteRequest() {
        // Given - Delete request missing matricule plateforme field
        addressLinePutRequest.setMotif(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu.S); // Delete motif
        addressLinePutRequest.setMatriculePlateforme(null); // Missing required field

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le matricule plateforme ne peut pas être nul");
    }
}
