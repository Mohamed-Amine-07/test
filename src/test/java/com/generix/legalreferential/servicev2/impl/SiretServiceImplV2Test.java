package com.generix.legalreferential.servicev2.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.response.SiretRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.SiretMapper;
import com.generix.legalreferential.servicev2.mapper.AnnuaireSiretMapperV2;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

class SiretServiceImplV2Test {

    @Mock
    private SiretRepository siretRepository;

    @Mock
    private AnnuaireSiretMapperV2 annuaireSiretMapperV2;

    @Mock
    private SiretMapper siretMapper;

    @InjectMocks
    private SiretServiceImplV2 siretService;

    private Siret siret;
    private EtablissementPayloadHisto payload;
    private EtablissementPayloadHistoUle payloadUle;
    private SiretDTO siretDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        siret = new Siret();
        siret.setSiret("12345678900011");

        payload = new EtablissementPayloadHisto();
        payload.setSiret("12345678900011");

        payloadUle = new EtablissementPayloadHistoUle();
        payloadUle.setSiret("12345678900011");

        siretDTO = new SiretDTO();
        siretDTO.setSiret("12345678900011");
    }

    @Test
    void searchByCriteria_shouldReturnResults() {
        // given
        SearchSiret search = new SearchSiret();
        SearchSiretTrisInner tris = new SearchSiretTrisInner();
        tris.setChamp(ChampSiret.SIRET);
        tris.setOrdre(Ordre.ASCENDANT);
        search.setTris(List.of(tris));

        search.setChamps(
            List.of(
                ChampSiret.SIRET,
                ChampSiret.SIREN,
                ChampSiret.DENOMINATION,
                ChampSiret.TYPEETABLISSEMENT,
                ChampSiret.DIFFUSIBLE,
                ChampSiret.ETATADMINISTRATIF,
                ChampSiret.ADRESSE
            )
        );
        search.setInclure(List.of(SearchSiret.InclureEnum.SIREN));

        when(siretRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(new PageImpl<>(List.of(siret)));

        // stub
        when(annuaireSiretMapperV2.siretToEtablissementPayloadHistoUleForSearch(eq(siret), anyList(), anyList())).thenReturn(payloadUle);

        // when
        SiretRecherchePost200Response response = siretService.searchByCriteria(search);

        // then
        assertThat(response.getNombreTotalResultats()).isEqualTo(1);
        assertThat(response.getResultats()).hasSize(1);
        assertThat(response.getResultats().get(0)).usingRecursiveComparison().isEqualTo(payloadUle);
    }

    @Test
    void searchByCriteria_shouldReturnEmptyResults() {
        SearchSiret search = new SearchSiret();

        when(siretRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());

        SiretRecherchePost200Response response = siretService.searchByCriteria(search);

        assertThat(response.getNombreTotalResultats()).isZero();
        assertThat(response.getResultats()).isNullOrEmpty();
    }

    @Test
    void searchByCriteria_shouldThrowException_whenNull() {
        assertThatThrownBy(() -> siretService.searchByCriteria(null))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("INVALID_SEARCH_REQUEST"));
    }

    // ✅ --- TEST findByIdInstance ---

    @Test
    void findByIdInstance_shouldReturnPayload_withChamps() {
        List<ChampSiret> champs = List.of(ChampSiret.SIRET);

        when(siretRepository.findById(1L)).thenReturn(Optional.of(siret));
        when(annuaireSiretMapperV2.siretToEtablissementPayloadHisto(siret, champs)).thenReturn(payload);

        Optional<EtablissementPayloadHisto> result = siretService.findByIdInstance(1, champs);

        assertThat(result).isPresent().contains(payload);
    }

    @Test
    void findByIdInstance_shouldReturnPayload_withoutChamps() {
        when(siretRepository.findById(1L)).thenReturn(Optional.of(siret));
        when(annuaireSiretMapperV2.siretToEtablissementPayloadHisto(siret)).thenReturn(payload);

        Optional<EtablissementPayloadHisto> result = siretService.findByIdInstance(1, null);

        assertThat(result).isPresent().contains(payload);
    }

    // ✅ --- TEST findByCodeInseeAndEnvigueur ---

    @Test
    void findByCodeInseeAndEnvigueur_shouldReturnPayload_withChamps() {
        Date date = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        List<ChampSiret> champs = List.of(ChampSiret.SIRET);

        when(siretRepository.findByCodeInseeAndEnvigueur(anyString(), any(LocalDateTime.class))).thenReturn(Optional.of(siret));
        when(annuaireSiretMapperV2.siretToEtablissementPayloadHistoUle(siret, champs, null)).thenReturn(payloadUle);

        Optional<EtablissementPayloadHistoUle> result = siretService.findByCodeInseeAndEnvigueur("12345678900011", date, champs, null);

        assertThat(result).isPresent().contains(payloadUle);
    }

    @Test
    void findByCodeInseeAndEnvigueur_shouldReturnPayload_withoutChamps() {
        Date date = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());

        when(siretRepository.findByCodeInseeAndEnvigueur(anyString(), any(LocalDateTime.class))).thenReturn(Optional.of(siret));
        when(annuaireSiretMapperV2.siretToEtablissementPayloadHistoUle(siret)).thenReturn(payloadUle);

        Optional<EtablissementPayloadHistoUle> result = siretService.findByCodeInseeAndEnvigueur("12345678900011", date, null, null);

        assertThat(result).isPresent().contains(payloadUle);
    }

    // ✅ --- TEST findBysiret ---

    @Test
    void findBysiret_shouldReturnDto() {
        when(siretRepository.findBySiret("12345678900011")).thenReturn(Optional.of(siret));
        when(siretMapper.toDto(siret)).thenReturn(siretDTO);

        SiretDTO result = siretService.findBysiret("12345678900011");

        assertThat(result).isEqualTo(siretDTO);
    }

    @Test
    void findBysiret_shouldThrowException_whenNotFound() {
        when(siretRepository.findBySiret(anyString())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> siretService.findBysiret("notfound"))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("SIRET_NOT_FOUND"));
    }

    // ✅ --- TEST findLatestActiveSiret ---

    @Test
    void findLatestActiveSiret_shouldReturnDto() {
        when(siretRepository.findLatestActiveSiret(anyString())).thenReturn(List.of(siret));
        when(siretMapper.toDto(siret)).thenReturn(siretDTO);

        Optional<SiretDTO> result = siretService.findLatestActiveSiret("12345678900011");

        assertThat(result).isPresent().contains(siretDTO);
    }

    @Test
    void findLatestActiveSiret_shouldReturnEmpty_whenNoResult() {
        when(siretRepository.findLatestActiveSiret(anyString())).thenReturn(Collections.emptyList());

        Optional<SiretDTO> result = siretService.findLatestActiveSiret("notfound");

        assertThat(result).isEmpty();
    }
}
