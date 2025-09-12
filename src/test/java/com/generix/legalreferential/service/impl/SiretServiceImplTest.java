package com.generix.legalreferential.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.repository.*;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireSiretWithSirenDTO;
import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.response.*;
import com.generix.legalreferential.service.mapper.SiretMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireSiretMapper;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

@ExtendWith(MockitoExtension.class)
class SiretServiceImplTest {

  @Mock
  private SiretRepository siretRepository;
  @Mock
  private SirenRepository sirenRepository;
  @Mock
  private SiretMapper siretMapper;
  @Mock
  private AnnuaireSiretMapper annuaireSiretMapper;

  @InjectMocks
  private SiretServiceImpl siretService;

  private Siret siret;
  private SiretDTO siretDTO;
  private AnnuaireSiretResponse annuaireResponse;

  @BeforeEach
  void setUp() {
    siret = new Siret();
    siret.setInstanceID(1L);
    siret.setSiret("12345678900011");
    siret.setDenomination("Test Etablissement");
    siret.setEstablishmentType(EstablishmentType.P);
    siret.setStatus(Statut.A);
    siret.setDiffusible(StatutDiffusion.O);

    siretDTO = new SiretDTO();
    siretDTO.setInstanceID(1L);
    siretDTO.setSiret("12345678900011");

    annuaireResponse = new AnnuaireSiretResponse();
    annuaireResponse.setSiret("12345678900011");
  }

  @Test
  void save_shouldReturnSavedDTO() {
    when(siretMapper.toEntity(eq(siretDTO))).thenReturn(siret);
    when(siretRepository.save(eq(siret))).thenReturn(siret);
    when(siretMapper.toDto(eq(siret))).thenReturn(siretDTO);

    SiretDTO result = siretService.save(siretDTO);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
    verify(siretRepository).save(eq(siret));
  }

  @Test
  void update_shouldReturnUpdatedDTO() {
    when(siretMapper.toEntity(eq(siretDTO))).thenReturn(siret);
    when(siretRepository.save(eq(siret))).thenReturn(siret);
    when(siretMapper.toDto(eq(siret))).thenReturn(siretDTO);

    SiretDTO result = siretService.update(siretDTO);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
  }

  @Test
  void partialUpdate_shouldUpdateAndReturnDTO() {
    when(siretRepository.findById(eq(1L))).thenReturn(Optional.of(siret));
    when(siretRepository.save(eq(siret))).thenReturn(siret);
    when(siretMapper.toDto(eq(siret))).thenReturn(siretDTO);

    SiretDTO result = siretService.partialUpdate(siretDTO).orElse(null);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
  }

  @Test
  void findBySiret_shouldReturnDTO() {
    siret.setSiret("12345678900011");
    siretDTO.setSiret("12345678900011");

    when(siretRepository.findLatestActiveSiret(eq("12345678900011")))
        .thenReturn(List.of(siret));
    when(siretMapper.toDto(eq(siret))).thenReturn(siretDTO);

    SiretDTO result = siretService.findBySiret("12345678900011").orElse(null);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
    verify(siretRepository).findLatestActiveSiret(eq("12345678900011"));
    verify(siretMapper).toDto(eq(siret));
  }




  @Test
  void findByIdInstance_shouldReturnMappedDTO() {
    when(siretRepository.findById(eq(1L))).thenReturn(Optional.of(siret));
    when(annuaireSiretMapper.siretToAnnuaireSiretDTO(eq(siret))).thenReturn(annuaireResponse);

    AnnuaireSiretResponse result = siretService.findByIdInstance(1L, null).orElse(null);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
  }

  @Test
  void findByCodeInseeAndEnvigueur_shouldReturnMappedDTO() {
    LocalDate dateObservation = LocalDate.now();
    AnnuaireSiretWithSirenDTO siretWithSirenDTO = new AnnuaireSiretWithSirenDTO();
    siretWithSirenDTO.setSiret("12345678900011");

    when(siretRepository.findByCodeInseeAndEnvigueur(eq("75056"), eq(dateObservation.atTime(23, 59, 59))))
        .thenReturn(Optional.of(siret));
    when(annuaireSiretMapper.siretToAnnuaireSiretWithSirenDTO(eq(siret)))
        .thenReturn(siretWithSirenDTO);

    AnnuaireSiretResponse result =
        siretService.findByCodeInseeAndEnvigueur("75056", dateObservation, null, null).orElse(null);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
  }

  @Test
  void searchByCriteria_shouldReturnResults() {
    AnnuaireSiretRequestFiltresDTO request = new AnnuaireSiretRequestFiltresDTO();

    Page<Siret> page = new PageImpl<>(List.of(siret));

    when(siretRepository.findAll(
        org.mockito.ArgumentMatchers.<org.springframework.data.jpa.domain.Specification<Siret>>any(),
        org.mockito.ArgumentMatchers.<org.springframework.data.domain.Pageable>any()
    )).thenReturn(page);

    SearchAnnuaireSiretResponse response = (SearchAnnuaireSiretResponse) siretService.searchByCriteria(request);

    assertEquals(1, response.getResultats().size());
  }



  @Test
  void searchByCriteria_shouldReturnEmptyResponseWhenNoResults() {
    AnnuaireSiretRequestFiltresDTO request = new AnnuaireSiretRequestFiltresDTO();

    when(siretRepository.findAll(
        org.mockito.ArgumentMatchers.<org.springframework.data.jpa.domain.Specification<Siret>>any(),
        org.mockito.ArgumentMatchers.<org.springframework.data.domain.Pageable>any())
    ).thenReturn(Page.empty());

    SearchAnnuaireSiretResponse response = (SearchAnnuaireSiretResponse) siretService.searchByCriteria(request);

    assertEquals(0, response.getNombre_total_resultats());
  }

  @Test
  void delete_shouldRemoveEntity() {
    doNothing().when(siretRepository).deleteById(eq(1L));
    siretService.delete(1L);
    verify(siretRepository).deleteById(eq(1L));
  }

  @Test
  void findLatestActiveSiret_shouldReturnLatest() {
    when(siretRepository.findLatestActiveSiret(eq("12345678900011"))).thenReturn(List.of(siret));
    when(siretMapper.toDto(eq(siret))).thenReturn(siretDTO);

    SiretDTO result = siretService.findLatestActiveSiret("12345678900011").orElse(null);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
  }

  @Test
  void updateSiret_shouldReturnUpdatedDTO() {
    when(siretMapper.toEntity(eq(siretDTO))).thenReturn(siret);
    when(siretRepository.save(eq(siret))).thenReturn(siret);
    when(siretMapper.toDto(eq(siret))).thenReturn(siretDTO);

    SiretDTO result = siretService.update(siretDTO);

    assertNotNull(result);
    assertEquals("12345678900011", result.getSiret());
    verify(siretRepository, times(1)).save(eq(siret));
  }


}
