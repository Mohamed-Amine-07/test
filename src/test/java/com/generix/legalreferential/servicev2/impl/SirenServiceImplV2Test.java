package com.generix.legalreferential.servicev2.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.dtov2.annuaire.UniteLegalePayloadHisto;
import com.generix.legalreferential.dtov2.enumeration.ChampSiren;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.mapper.AnnuaireSirenMapperV2;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

class SirenServiceImplV2Test {

    @Mock
    private SirenRepository sirenRepository;

    @Mock
    private AnnuaireSirenMapperV2 annuaireSirenMapperV2;

    @InjectMocks
    private SirenServiceImplV2 sirenService;

    private Siren siren;
    private UniteLegalePayloadHisto payload;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        siren = new Siren();
        siren.setSiren("123456789");

        payload = new UniteLegalePayloadHisto();
        payload.setSiren("123456789");
    }

    // ✅ --- TEST searchByCriteria ---

    @Test
    void searchByCriteria_shouldReturnResults() {
        SearchSiren search = new SearchSiren();
        search.setTris(List.of(new SearchSirenTrisInner()));

        when(sirenRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(new PageImpl<>(List.of(siren)));

        when(annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(siren, null)).thenReturn(payload);

        var response = sirenService.searchByCriteria(search);

        assertThat(response.getNombreTotalResultats()).isEqualTo(1);
        assertThat(response.getResultats()).containsExactly(payload);

        verify(sirenRepository).findAll(any(Specification.class), any(Pageable.class));
        verify(annuaireSirenMapperV2).sirenToUniteLegalePayloadHisto(siren, null);
    }

    @Test
    void searchByCriteria_shouldReturnEmptyResults() {
        SearchSiren search = new SearchSiren();

        when(sirenRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());

        var response = sirenService.searchByCriteria(search);

        assertThat(response.getNombreTotalResultats()).isZero();
        assertThat(response.getResultats()).isNullOrEmpty();
    }

    @Test
    void searchByCriteria_shouldThrowException_whenRequestIsNull() {
        assertThatThrownBy(() -> sirenService.searchByCriteria(null))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("INVALID_SEARCH_REQUEST"));
    }

    // ✅ --- TEST findByCodeInseeAndEnvigueur ---

    @Test
    void findByCodeInseeAndEnvigueur_shouldReturnPayload_withChamps() {
        Date date = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        List<ChampSiren> champs = List.of(ChampSiren.SIREN);

        when(sirenRepository.findByCodeInseeAndEnvigueur(anyString(), any(LocalDateTime.class))).thenReturn(Optional.of(siren));

        when(annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(siren, champs)).thenReturn(payload);

        Optional<UniteLegalePayloadHisto> result = sirenService.findByCodeInseeAndEnvigueur("123456789", date, champs);

        assertThat(result).isPresent().contains(payload);
    }

    @Test
    void findByCodeInseeAndEnvigueur_shouldReturnPayload_withoutChamps() {
        Date date = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());

        when(sirenRepository.findByCodeInseeAndEnvigueur(anyString(), any(LocalDateTime.class))).thenReturn(Optional.of(siren));

        when(annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(siren, null)).thenReturn(payload);

        Optional<UniteLegalePayloadHisto> result = sirenService.findByCodeInseeAndEnvigueur("123456789", date, null);

        assertThat(result).isPresent().contains(payload);
    }

    // ✅ --- TEST findByIdInstance ---

    @Test
    void findByIdInstance_shouldReturnPayload_withChamps() {
        List<ChampSiren> champs = List.of(ChampSiren.SIREN);

        when(sirenRepository.findById(1L)).thenReturn(Optional.of(siren));
        when(annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(siren, champs)).thenReturn(payload);

        Optional<UniteLegalePayloadHisto> result = sirenService.findByIdInstance(1, champs);

        assertThat(result).isPresent().contains(payload);
    }

    @Test
    void findByIdInstance_shouldReturnPayload_withoutChamps() {
        when(sirenRepository.findById(1L)).thenReturn(Optional.of(siren));
        when(annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(siren, null)).thenReturn(payload);

        Optional<UniteLegalePayloadHisto> result = sirenService.findByIdInstance(1, null);

        assertThat(result).isPresent().contains(payload);
    }
}
