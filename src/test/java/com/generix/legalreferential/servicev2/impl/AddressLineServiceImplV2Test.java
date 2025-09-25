package com.generix.legalreferential.servicev2.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.version.*;
import com.generix.legalreferential.servicev2.feignclient.PPFInterfaceLigneAnnuaireV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireAddressLineMapperV2;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.openapitools.jackson.nullable.JsonNullable;

class AddressLineServiceImplV2Test {

    @Mock
    private PPFInterfaceLigneAnnuaireV2 ppfInterfaceLigneAnnuaireV2;

    @Mock
    private AddressLineRepository addressLineRepository;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private AddressLineMapper addressLineMapper;

    @Mock
    private AnnuaireAddressLineMapperV2 annuaireAddressLineMapperV2;

    @Mock
    private PlatformService platformService;

    @Mock
    private SirenService sirenService;

    @Mock
    private SiretService siretService;

    @Mock
    private RoutingCodeService routingCodeService;

    @InjectMocks
    private AddressLineServiceImplV2 service;

    private AddressLine addressLine;
    private AddressLineDTO addressLineDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service.ppfEnabled = false;
        addressLine = new AddressLine();
        addressLine.setInstanceID(1L);
        addressLine.setEffectBeginDate(LocalDate.now().plusDays(1));
        Platform platform = new Platform();
        platform.setPlatformMatricule("PLT123");
        addressLine.setFkAddressLinePlatform(platform);
        addressLineDTO = new AddressLineDTO();
        addressLineDTO.setInstanceID(1L);
    }

    @Test
    void save_shouldPersistAddressLine() {
        when(addressLineMapper.toEntity(eq(addressLineDTO))).thenReturn(addressLine);
        when(addressLineRepository.save(eq(addressLine))).thenReturn(addressLine);
        when(addressLineMapper.toDto(eq(addressLine))).thenReturn(addressLineDTO);
        AddressLineDTO result = service.save(addressLineDTO);
        assertThat(result).isEqualTo(addressLineDTO);
    }

    @Test
    void findLigneAnnuaireByIdentifiantAdressage_shouldReturnResponse() {
        InlineResponse200 response = new InlineResponse200();
        when(addressLineRepository.findByIdentifiantAdressage(anyString(), any(LocalDate.class))).thenReturn(Optional.of(addressLine));
        when(annuaireAddressLineMapperV2.addressLineToInlineResponse200(eq(addressLine))).thenReturn(response);
        InlineResponse200 result = service.findLigneAnnuaireByIdentifiantAdressage("ID", LocalDate.now(), null, null);
        assertThat(result).isEqualTo(response);
    }

    @Test
    void findLigneAnnuaireByIdentifiantAdressage_shouldThrow_whenNotFound() {
        when(addressLineRepository.findByIdentifiantAdressage(anyString(), any(LocalDate.class))).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findLigneAnnuaireByIdentifiantAdressage("ID", LocalDate.now(), null, null))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("ADDRESS_LINE_NOT_FOUND"));
    }

    @Test
    void findLigneAnnuaireByInstanceId_shouldReturnResponse() {
        LigneAnnuairePayloadHisto payload = new LigneAnnuairePayloadHisto();
        when(addressLineRepository.findByInstanceID(eq(1L))).thenReturn(Optional.of(addressLine));
        when(annuaireAddressLineMapperV2.addressLineToLigneAnnuairePayloadHisto(eq(addressLine))).thenReturn(payload);
        LigneAnnuairePayloadHisto result = service.findLigneAnnuaireByInstanceId(1, UUID.randomUUID(), "fr", null);
        assertThat(result).isEqualTo(payload);
    }

    @Test
    void findLigneAnnuaireByInstanceId_shouldThrow_whenNotFound() {
        when(addressLineRepository.findByInstanceID(eq(1L))).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findLigneAnnuaireByInstanceId(1, UUID.randomUUID(), "fr", null))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("ADDRESS_LINE_NOT_FOUND"));
    }

    @Test
    void deleteAnnuaireAddresseLine_shouldDeleteSuccessfully_whenFutureBeginDate() {
        when(addressLineRepository.findById(eq(1L))).thenReturn(Optional.of(addressLine));
        service.deleteAnnuaireAddresseLine(1, UUID.randomUUID(), "fr", List.of());
        verify(addressLineRepository).delete(eq(addressLine));
    }

    @Test
    void deleteAnnuaireAddresseLine_shouldThrow_whenAlreadyStarted() {
        addressLine.setEffectBeginDate(LocalDate.now().minusDays(1));
        when(addressLineRepository.findById(eq(1L))).thenReturn(Optional.of(addressLine));
        assertThatThrownBy(() -> service.deleteAnnuaireAddresseLine(1, UUID.randomUUID(), "fr", List.of()))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("DELETION_IMPOSSIBLE"));
    }

    @Test
    void patchAnnuaireAdresseLine_shouldUpdateSuccessfully() {
        UpdatePatchLigneAnnuaireBody body = new UpdatePatchLigneAnnuaireBody();
        body.setDateFinEffet(JsonNullable.of(LocalDate.now().plusDays(5)));
        when(addressLineRepository.findByInstanceIDWithRelations(eq(1L))).thenReturn(Optional.of(addressLine));
        when(addressLineMapper.toDto(eq(addressLine))).thenReturn(addressLineDTO);
        when(addressLineMapper.toEntity(eq(addressLineDTO))).thenReturn(addressLine);
        when(addressLineRepository.save(any(AddressLine.class))).thenReturn(addressLine);
        service.patchAnnuaireAdresseLine(1, body, UUID.randomUUID(), "fr", List.of());
        verify(addressLineRepository).delete(eq(addressLine));
    }

    @Test
    void createligneAnnuaire_shouldCreateSuccessfully() {
        CreateLigneAnnuaireBody body = new CreateLigneAnnuaireBody();
        body.setPeriodeEffet(new CreateLigneAnnuaireBodyPeriodeEffet().dateDebutEffet(LocalDate.now().plusDays(1)));
        CreateLigneAnnuaireBodyInformationAdressage info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiren("123456789");
        info.setSiret("12345678900011");
        info.setIdentifiantRoutage("RC123");
        info.setSuffixeAdressage("01");
        body.setInformationAdressage(info);
        AddressLineDTO addressLineDTO = new AddressLineDTO();
        addressLineDTO.setInstanceID(1L);
        addressLineDTO.setAddressLineID("123456789-01");
        addressLineDTO.setEffectBeginDate(LocalDate.now().plusDays(1));
        when(annuaireAddressLineMapperV2.createAdresseLineDtoFromPPF(any(LigneAnnuairePost201Response.class), eq(body))).thenReturn(
            addressLineDTO
        );
        AddressLine addressLine = new AddressLine();
        addressLine.setInstanceID(1L);
        when(addressLineMapper.toEntity(eq(addressLineDTO))).thenReturn(addressLine);
        when(addressLineRepository.save(eq(addressLine))).thenReturn(addressLine);
        var result = service.CreateligneAnnuaire(body, UUID.randomUUID(), "fr", List.of());
        assertThat(result).isNotNull();
        verify(addressLineRepository).save(eq(addressLine));
    }

    @Test
    void putligneAnnuaireByIdInstanceid_shouldUpdateSuccessfully() {
        UpdatePutLigneAnnuaireBody body = new UpdatePutLigneAnnuaireBody();
        body.setMatriculePlateforme("PLT123");
        body.setDateFinEffet(JsonNullable.of(LocalDate.now().plusDays(10)));
        PlatformDTO platformDTO = new PlatformDTO();
        platformDTO.setPlatformMatricule("PLT123");
        when(addressLineRepository.findByInstanceIDWithRelations(eq(1L))).thenReturn(Optional.of(addressLine));
        when(platformService.findByMatricule(eq("PLT123"))).thenReturn(Optional.of(platformDTO));
        when(addressLineMapper.toDto(eq(addressLine))).thenReturn(addressLineDTO);
        when(addressLineMapper.toEntity(eq(addressLineDTO))).thenReturn(addressLine);
        when(addressLineRepository.save(any(AddressLine.class))).thenReturn(addressLine);
        var result = service.PutligneAnnuaireByIdInstanceid(1, body, UUID.randomUUID(), "fr", List.of());
        assertThat(result).isNotNull();
    }

    @Test
    void validateRequestForAdresseLine_shouldThrow_whenSirenMandatory() {
        assertThatThrownBy(() -> service.validateRequestForAdresseLine("", "", "", "", "", "", "", true, false))
            .isInstanceOf(AnnuaireException.class)
            .satisfies(ex -> assertThat(((AnnuaireException) ex).getTitle()).isEqualTo("SIREN_IS_MANDATORY"));
    }

    @Test
    void checkEndDate_shouldReturnFalse_whenEndBeforeStart() {
        boolean result = service.checkEndDate(LocalDate.now().plusDays(5), LocalDate.now().plusDays(1));
        assertThat(result).isFalse();
    }
}
