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

import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireSiretWithSirenDTO;
import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireSearchResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSiretResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSiretResponse;
import com.generix.legalreferential.service.version.SiretService;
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
class AnnuaireSiretResourceTest {

  @Mock
  private SiretService siretService;

  @InjectMocks
  private AnnuaireSiretResource annuaireSiretResource;

  @BeforeEach
  void setup() {
    MockitoAnnotations.openMocks(this);
    annuaireSiretResource = new AnnuaireSiretResource(siretService);
  }

  @Test
  void testGetSiretByIdInstance_ReturnsFound() {
    Long idInstance = 42L;
    List<String> champs = Arrays.asList("siret", "denomination");

    AnnuaireSiretResponse response = new AnnuaireSiretResponse();
    response.setSiret("12345678901234");

    when(siretService.findByIdInstance(idInstance, champs)).thenReturn(Optional.of(response));

    ResponseEntity<AnnuaireSiretResponse> result = annuaireSiretResource.getSiretByIdInstance(idInstance, champs, null);

    assertThat(result.getStatusCodeValue()).isEqualTo(200);
    assertThat(result.getBody()).isEqualTo(response);
    verify(siretService, times(1)).findByIdInstance(idInstance, champs);
  }

  @Test
  void testGetSiretByIdInstance_ReturnsNotFound() {
    Long idInstance = 42L;
    List<String> champs = Collections.emptyList();

    when(siretService.findByIdInstance(eq(idInstance), anyList())).thenReturn(Optional.empty());

    assertThrows(ResponseStatusException.class, () -> {
      annuaireSiretResource.getSiretByIdInstance(idInstance, champs, null);
    });

    verify(siretService, times(1)).findByIdInstance(eq(idInstance), anyList());
  }

  @Test
  void testGetSiretByIdInstance_ThrowsBadRequestAlertException_WhenChampsInvalid() {
    Long instanceID = 1L;
    List<String> champsInvalid = Arrays.asList("invalidField");

    assertThrows(RuntimeException.class, () -> {
      annuaireSiretResource.getSiretByIdInstance(instanceID, champsInvalid, null);
    });

    verify(siretService, never()).findByIdInstance(anyLong(), anyList());
  }

  @Test
  void testGetSirenByCodeInsee_ReturnsFound() {
    String siret = "70204275500240";
    LocalDate dateObservation = LocalDate.of(2024, 1, 1);
    List<String> champs = Arrays.asList("siret");
    List<String> inclure = Arrays.asList("siren");

    AnnuaireSiretWithSirenDTO response = new AnnuaireSiretWithSirenDTO();
    response.setSiret(siret);

    when(siretService.findByCodeInseeAndEnvigueur(siret, dateObservation, champs, inclure)).thenReturn(Optional.of(response));

    ResponseEntity<AnnuaireSiretWithSirenDTO> result = annuaireSiretResource.getSirenByCodeInsee(siret, dateObservation, champs, inclure, null);

    assertThat(result.getStatusCodeValue()).isEqualTo(200);
    assertThat(result.getBody()).isEqualTo(response);

    verify(siretService, times(1)).findByCodeInseeAndEnvigueur(siret, dateObservation, champs, inclure);
  }

  @Test
  void testGetSirenByCodeInsee_ReturnsNotFound() {
    String siret = "70204275500240";
    LocalDate dateObservation = LocalDate.now();
    List<String> champs = Collections.emptyList();
    List<String> inclure = Collections.emptyList();

    when(siretService.findByCodeInseeAndEnvigueur(eq(siret), eq(dateObservation), anyList(), anyList()))
        .thenReturn(Optional.empty());

    assertThrows(ResponseStatusException.class, () -> {
      annuaireSiretResource.getSirenByCodeInsee(siret, dateObservation, champs, inclure, null);
    });

    verify(siretService, times(1)).findByCodeInseeAndEnvigueur(eq(siret), eq(dateObservation), anyList(), anyList());
  }

  @Test
  void testGetSirenByCodeInsee_ThrowsBadRequestAlertException_WhenChampsInvalid() {
    String siret = "70204275500240";
    List<String> champsInvalid = Arrays.asList("invalidField");

    assertThrows(RuntimeException.class, () -> {
      annuaireSiretResource.getSirenByCodeInsee(siret, LocalDate.now(), champsInvalid, null, null);
    });

    verify(siretService, never()).findByCodeInseeAndEnvigueur(anyString(), any(), anyList(), anyList());
  }

  @Test
  void testGetSirenByCodeInsee_ThrowsBadRequestAlertException_WhenInclureInvalid() {
    String siret = "70204275500240";
    List<String> inclureInvalid = Arrays.asList("invalidInclure");

    assertThrows(RuntimeException.class, () -> {
      annuaireSiretResource.getSirenByCodeInsee(siret, LocalDate.now(), null, inclureInvalid, null);
    });

    verify(siretService, never()).findByCodeInseeAndEnvigueur(anyString(), any(), anyList(), anyList());
  }

  @Test
  void testSearchEtablissement_ReturnsOk() {
    AnnuaireSiretRequestFiltresDTO requestFiltresDTO = new AnnuaireSiretRequestFiltresDTO();
    requestFiltresDTO.setLimite(10L);

    SearchAnnuaireSiretResponse response = new SearchAnnuaireSiretResponse();
    response.setNombre_total_resultats(5L);

    when(siretService.searchByCriteria(requestFiltresDTO)).thenReturn(response);

    ResponseEntity<IAnnuaireSearchResponse> result = annuaireSiretResource.searchEtablissement("fr", requestFiltresDTO, null);

    assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(result.getBody()).isEqualTo(response);

    verify(siretService, times(1)).searchByCriteria(requestFiltresDTO);
  }

  @Test
  void testSearchEtablissement_ReturnsPartialContent() {
    AnnuaireSiretRequestFiltresDTO requestFiltresDTO = new AnnuaireSiretRequestFiltresDTO();
    requestFiltresDTO.setLimite(1L);

    SearchAnnuaireSiretResponse response = new SearchAnnuaireSiretResponse();
    response.setNombre_total_resultats(5L); // total results > limit

    when(siretService.searchByCriteria(requestFiltresDTO)).thenReturn(response);

    ResponseEntity<IAnnuaireSearchResponse> result = annuaireSiretResource.searchEtablissement("fr", requestFiltresDTO, null);

    assertThat(result.getStatusCode()).isEqualTo(HttpStatus.PARTIAL_CONTENT);
    assertThat(result.getBody()).isEqualTo(response);

    verify(siretService, times(1)).searchByCriteria(requestFiltresDTO);
  }
}
