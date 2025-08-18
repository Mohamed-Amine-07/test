package com.generix.legalreferential.web.rest.annuairepublic.v1;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireSearchResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSirenResponse;
import com.generix.legalreferential.service.version.SirenService;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class AnnuaireSirenResourceTest {

  @Mock
  private SirenService sirenService;

  @InjectMocks
  private AnnuaireSirenResource annuaireSirenResource;

  @BeforeEach
  void setup() {
    MockitoAnnotations.openMocks(this);
    annuaireSirenResource = new AnnuaireSirenResource(sirenService);
  }

  @Test
  void testSearchEtablissement_ReturnsOk() {
    AnnuaireSirenRequestFiltresDTO requestFiltresDTO = new AnnuaireSirenRequestFiltresDTO();
    requestFiltresDTO.setLimite(10L);

    SearchAnnuaireSirenResponse response = new SearchAnnuaireSirenResponse();
    response.setNombre_total_resultats(5L);

    when(sirenService.searchByCriteria(requestFiltresDTO)).thenReturn(response);

    ResponseEntity<IAnnuaireSearchResponse> result = annuaireSirenResource.searchEtablissement("fr", requestFiltresDTO, null);

    assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(result.getBody()).isEqualTo(response);

    verify(sirenService, times(1)).searchByCriteria(requestFiltresDTO);
  }

  @Test
  void testSearchEtablissement_ReturnsPartialContent() {
    AnnuaireSirenRequestFiltresDTO requestFiltresDTO = new AnnuaireSirenRequestFiltresDTO();
    requestFiltresDTO.setLimite(1L);

    SearchAnnuaireSirenResponse response = new SearchAnnuaireSirenResponse();
    response.setNombre_total_resultats(5L); // total results > limit

    when(sirenService.searchByCriteria(requestFiltresDTO)).thenReturn(response);

    ResponseEntity<IAnnuaireSearchResponse> result = annuaireSirenResource.searchEtablissement("fr", requestFiltresDTO, null);

    assertThat(result.getStatusCode()).isEqualTo(HttpStatus.PARTIAL_CONTENT);
    assertThat(result.getBody()).isEqualTo(response);

    verify(sirenService, times(1)).searchByCriteria(requestFiltresDTO);
  }

  @Test
  void testGetSirenByCodeInsee_ReturnsFound() {
    String siren = "123456789";
    LocalDate dateObservation = LocalDate.of(2024, 1, 1);
    List<String> champs = Arrays.asList("siren", "raisonSociale");

    AnnuaireSirenResponse response = new AnnuaireSirenResponse();
    response.setSiren(siren);

    when(sirenService.findByCodeInseeAndEnvigueur(siren, dateObservation, champs)).thenReturn(Optional.of(response));

    ResponseEntity<AnnuaireSirenResponse> result = annuaireSirenResource.getSirenByCodeInsee(siren, dateObservation, champs, null);

    assertThat(result.getStatusCodeValue()).isEqualTo(200);
    assertThat(result.getBody()).isEqualTo(response);

    verify(sirenService, times(1)).findByCodeInseeAndEnvigueur(siren, dateObservation, champs);
  }

  @Test
  void testGetSirenByCodeInsee_ReturnsNotFound() {
    String siren = "123456789";
    LocalDate dateObservation = LocalDate.now();
    List<String> champs = Collections.emptyList();

    when(sirenService.findByCodeInseeAndEnvigueur(eq(siren), eq(dateObservation), anyList())).thenReturn(Optional.empty());

    assertThrows(ResponseStatusException.class, () -> {
      annuaireSirenResource.getSirenByCodeInsee(siren, dateObservation, champs, null);
    });

    verify(sirenService, times(1)).findByCodeInseeAndEnvigueur(eq(siren), eq(dateObservation), anyList());
  }

  @Test
  void testGetSirenByCodeInsee_ThrowsBadRequestAlertException_WhenChampsInvalid() {
    String siren = "123456789";
    List<String> champsInvalid = Arrays.asList("invalidField");

    assertThrows(RuntimeException.class, () -> {
      annuaireSirenResource.getSirenByCodeInsee(siren, LocalDate.now(), champsInvalid, null);
    });

    verify(sirenService, never()).findByCodeInseeAndEnvigueur(anyString(), any(), anyList());
  }

  @Test
  void testGetSirenByIdInstance_ReturnsFound() {
    Long idInstance = 42L;
    List<String> champs = Arrays.asList("siren", "raisonSociale");

    AnnuaireSirenResponse response = new AnnuaireSirenResponse();
    response.setSiren("123456789");

    when(sirenService.findByIdInstance(idInstance, champs)).thenReturn(Optional.of(response));

    ResponseEntity<AnnuaireSirenResponse> result = annuaireSirenResource.getSirenByIdInstance(idInstance, champs, null);

    assertThat(result.getStatusCodeValue()).isEqualTo(200);
    assertThat(result.getBody()).isEqualTo(response);

    verify(sirenService, times(1)).findByIdInstance(idInstance, champs);
  }

  @Test
  void testGetSirenByIdInstance_ReturnsNotFound() {
    Long idInstance = 42L;
    List<String> champs = Collections.emptyList();

    when(sirenService.findByIdInstance(eq(idInstance), anyList())).thenReturn(Optional.empty());

    assertThrows(ResponseStatusException.class, () -> {
      annuaireSirenResource.getSirenByIdInstance(idInstance, champs, null);
    });

    verify(sirenService, times(1)).findByIdInstance(eq(idInstance), anyList());
  }

  @Test
  void testGetSirenByIdInstance_ThrowsBadRequestAlertException_WhenChampsInvalid() {
    Long instanceID = 1L;
    List<String> champsInvalid = Arrays.asList("invalidField");

    assertThrows(RuntimeException.class, () -> {
      annuaireSirenResource.getSirenByIdInstance(instanceID, champsInvalid, null);
    });

    verify(sirenService, never()).findByIdInstance(anyLong(), anyList());
  }
}
