package com.generix.legalreferential.servicev2.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.response.CodeRoutageRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.repository.*;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.feignclient.PPFInterfaceRoutingCode;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import com.generix.legalreferential.servicev2.ISiretServiceV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireRoutingCodeMapperV2;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

class RoutingCodeServiceImplV2Test {

    @Mock
    private RoutingCodeRepository routingCodeRepository;

    @Mock
    private AddressLineRepository addressLineRepository;

    @Mock
    private AnnuaireRoutingCodeMapperV2 annuaireRoutingCodeMapperV2;

    @Mock
    private PPFInterfaceRoutingCode ppfInterfaceRoutingCode;

    @Mock
    private RoutingCodeMapper routingCodeMapper;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private ISiretServiceV2 siretService;

    @InjectMocks
    private RoutingCodeServiceImplV2 routingCodeService;

    private RoutingCode routingCode;
    private RoutingCodeDTO routingCodeDTO;
    private CodeRoutagePayloadHisto payloadHisto;
    private CodeRoutagePayloadHistoUleEta payloadHistoUleEta;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        routingCode = new RoutingCode();
        routingCode.setInstanceID(1L);
        routingCode.setRoutingCodeID("RC123");
        routingCode.setFkRoutingCodeSiret(new Siret());
        routingCodeDTO = new RoutingCodeDTO();
        routingCodeDTO.setInstanceID(1L);
        routingCodeDTO.setRoutingCodeID("RC123");
        SiretDTO siretDTO = new SiretDTO();
        siretDTO.setSiret("12345678900011");
        routingCodeDTO.setFkRoutingCodeSiret(siretDTO);
        payloadHisto = new CodeRoutagePayloadHisto();
        payloadHisto.setIdentifiantRoutage("RC123");
        payloadHistoUleEta = new CodeRoutagePayloadHistoUleEta();
        payloadHistoUleEta.setIdentifiantRoutage("RC123");
    }

    @Test
    void save_shouldPersistRoutingCode() {
        when(routingCodeMapper.toEntity(eq(routingCodeDTO))).thenReturn(routingCode);
        when(routingCodeRepository.save(eq(routingCode))).thenReturn(routingCode);
        when(routingCodeMapper.toDto(eq(routingCode))).thenReturn(routingCodeDTO);
        RoutingCodeDTO result = routingCodeService.save(routingCodeDTO);
        assertThat(result).isEqualTo(routingCodeDTO);
    }

    @Test
    void delete_shouldInvokeRepository() {
        routingCodeService.delete(1L);
        verify(routingCodeRepository).deleteById(eq(1L));
    }

    @Test
    void validateRequestRoutingcode_shouldThrow_whenSiretNotFound() {
        when(siretService.findLatestActiveSiret(eq("12345678900011"))).thenReturn(Optional.empty());
        assertThatThrownBy(() -> routingCodeService.validateRequestRoutingcode("12345678900011", "CODE", "RC123", false, 1L))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("SIRET_NOT_FOUND"));
    }

    @Test
    void validateRequestRoutingcode_shouldThrow_whenTypeIdentifiantEmpty() {
        assertThatThrownBy(() -> routingCodeService.validateRequestRoutingcode(null, "", "RC123", false, 1L))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("ROUTING_CODE_TYPE_IS_MANDATORY"));
    }

    @Test
    void validateRequestRoutingcode_shouldThrow_whenIdentifiantRoutageExists() {
        SiretDTO siretDTO = new SiretDTO();
        siretDTO.setSiret("12345678900011");
        when(siretService.findLatestActiveSiret(eq("12345678900011"))).thenReturn(Optional.of(siretDTO));
        when(routingCodeRepository.findLatestActiveRoutingCodeAndSiret(eq("RC123"), eq("12345678900011"))).thenReturn(
            Optional.of(routingCode)
        );
        assertThatThrownBy(() -> routingCodeService.validateRequestRoutingcode("12345678900011", "0224", "RC123", false, 1L))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("ROUTING_CODE_ALREADY_EXISTS"));
    }

    @Test
    void getCodeRoutageByIdInstance_shouldReturnPayload() {
        when(routingCodeRepository.findByInstanceID(eq(1L))).thenReturn(Optional.of(routingCode));
        when(annuaireRoutingCodeMapperV2.routingCodeToCodeRoutagePayloadHisto(eq(routingCode))).thenReturn(payloadHisto);
        CodeRoutagePayloadHisto result = routingCodeService.getCodeRoutageByIdInstance(1, null);
        assertThat(result).isEqualTo(payloadHisto);
    }

    @Test
    void getCodeRoutageByIdInstance_shouldThrow_whenNotFound() {
        when(routingCodeRepository.findByInstanceID(eq(1L))).thenReturn(Optional.empty());
        assertThatThrownBy(() -> routingCodeService.getCodeRoutageByIdInstance(1, null))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("ROUTING_CODE_NOT_FOUND"));
    }

    @Test
    void searchByCriteria_shouldReturnResults() {
        SearchCodeRoutage search = new SearchCodeRoutage();
        SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres();
        // Set at least one filter to make it non-empty
        SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage = new SearchCodeRoutageFiltresIdentifiantRoutage();
        identifiantRoutage.setValeur("RC123");
        filtres.setIdentifiantRoutage(identifiantRoutage);
        search.setFiltres(filtres);
        SearchCodeRoutageTrisInner tris = new SearchCodeRoutageTrisInner();
        tris.setChamp(ChampCodeRoutage.SIRET);
        tris.setOrdre(Ordre.ASCENDANT);
        search.setTris(List.of(tris));

        when(routingCodeRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(new PageImpl<>(List.of(routingCode)));
        when(routingCodeRepository.count(any(Specification.class))).thenReturn(1L);
        when(annuaireRoutingCodeMapperV2.entityToCodeRoutagePayloadHistoUleEta(eq(routingCode), isNull(), isNull())).thenReturn(
            payloadHistoUleEta
        );

        CodeRoutageRecherchePost200Response response = routingCodeService.searchByCriteria(search);
        assertThat(response.getNombreTotalResultats()).isEqualTo(1);
        assertThat(response.getResultats()).containsExactly(payloadHistoUleEta);
    }

    @Test
    void searchByCriteria_shouldReturnEmptyResults() {
        SearchCodeRoutage search = new SearchCodeRoutage();
        SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres();
        // Set at least one filter to make it non-empty
        SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage = new SearchCodeRoutageFiltresIdentifiantRoutage();
        identifiantRoutage.setValeur("NONEXISTENT");
        filtres.setIdentifiantRoutage(identifiantRoutage);
        search.setFiltres(filtres); // ✅ obligatoire

        when(routingCodeRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());
        when(routingCodeRepository.count(any(Specification.class))).thenReturn(0L);

        CodeRoutageRecherchePost200Response response = routingCodeService.searchByCriteria(search);
        assertThat(response.getNombreTotalResultats()).isZero();
        assertThat(response.getResultats()).isNullOrEmpty();
    }

    @Test
    void findByIdentifiantRoutageAndSiret_shouldReturnPayload() {
        Date date = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        when(
            routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(eq("RC123"), eq("12345678900011"), any(LocalDateTime.class))
        ).thenReturn(Optional.of(routingCode));
        when(annuaireRoutingCodeMapperV2.mapRoutingCodeToCodeRoutagePayloadHistoUleEta(eq(routingCode), isNull(), isNull())).thenReturn(
            payloadHistoUleEta
        );
        Optional<CodeRoutagePayloadHistoUleEta> result = routingCodeService.findByIdentifiantRoutageAndSiret(
            "12345678900011",
            "RC123",
            date,
            null,
            null
        );
        assertThat(result).isPresent().contains(payloadHistoUleEta);
    }

    @Test
    void findByIdentifiantRoutageAndSiret_shouldThrow_whenNotFound() {
        Date date = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        when(
            routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(eq("RC123"), eq("12345678900011"), any(LocalDateTime.class))
        ).thenReturn(Optional.empty());
        assertThatThrownBy(() -> routingCodeService.findByIdentifiantRoutageAndSiret("12345678900011", "RC123", date, null, null))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("ROUTING_CODE_NOT_FOUND"));
    }

    @Test
    void findByIdentifiantRoutageAndSiret_shouldUseCurrentDate_whenDateObservationIsNull() {
        when(
            routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(eq("RC123"), eq("12345678900011"), any(LocalDateTime.class))
        ).thenReturn(Optional.of(routingCode));
        when(annuaireRoutingCodeMapperV2.mapRoutingCodeToCodeRoutagePayloadHistoUleEta(eq(routingCode), isNull(), isNull())).thenReturn(
            payloadHistoUleEta
        );

        Optional<CodeRoutagePayloadHistoUleEta> result = routingCodeService.findByIdentifiantRoutageAndSiret(
            "12345678900011",
            "RC123",
            null, // null dateObservation should use current date
            null,
            null
        );

        assertThat(result).isPresent().contains(payloadHistoUleEta);
        // Verify that the repository was called with a LocalDateTime (current date at 23:59:59)
        verify(routingCodeRepository).findRoutingCodeWithSiretRoutingCodeID(eq("RC123"), eq("12345678900011"), any(LocalDateTime.class));
    }
}
