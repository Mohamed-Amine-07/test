package com.generix.legalreferential.web.rest;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.impl.AddressLineServiceImpl;
import com.generix.legalreferential.web.rest.errors.AlertException;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.validation.ValidationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AnnuaireAddressLineResourceIT {

    @InjectMocks
    private AddressLineServiceImpl addressLineServiceImpl;

    @Mock
    private PlatformService platformService;

    @Mock
    private SirenService sirenService;

    @Mock
    private SiretService siretService;

    @Mock
    private RoutingCodeService routingCodeService;

    @Mock
    private AddressLineRepository addressLineRepository;

    @Mock
    private PPFService ppfService;

    @InjectMocks
    private AnnuaireAddressLineResource annuaireAddressLineResource;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    private AnnuaireAdressLineRequestBody createValidRequestBody() {
        var periodeEffet = new PeriodeEffetDTO();
        periodeEffet.setDateDebutEffet("2024-01-01");
        periodeEffet.setDateFinEffet("2024-12-31");

        var infoAnnuaire = new InformationAnnuaireDTO();
        infoAnnuaire.setSiren("123456789");
        infoAnnuaire.setSiret("12345678901234");
        infoAnnuaire.setIdentifiantRoutage("R123");
        infoAnnuaire.setSuffixeAdressage(null);
        infoAnnuaire.setMatriculePlateforme("P123");

        var requestBody = new AnnuaireAdressLineRequestBody();
        requestBody.setPeriodeEffet(periodeEffet);
        requestBody.setInformationAnnuaire(infoAnnuaire);
        return requestBody;
    }

    private List<String> rattachmenets = Arrays.asList("123456789","12345678901234","R123");


    @Test
    void whenSirenIsMissing() {
        var exception = assertThrows(BadRequestAlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                null, "12345678901234", "R123", "P123", null,
                "2024-01-01", "2024-12-31", true
            )
        );
        assertEquals("siren is required", exception.getMessage());
    }

    @Test
    void whenMatriculePlateformeIsMissing() {
        var exception = assertThrows(BadRequestAlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                "123456789", "12345678901234", "R123", null, "Suffixe",
                "2024-01-01", "2024-12-31", true
            )
        );
        assertEquals("MatriculePlateforme is required", exception.getMessage());
    }
    @Test
    void whenSirenNotFound() {
        PlatformDTO mockPlatform = new PlatformDTO();
        when(sirenService.findBySiern("123456789")).thenReturn(Optional.empty());
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        var exception = assertThrows(BadRequestAlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                "123456789", "12345678901234", "R123", "MP123", "Suffixe",
                "2024-01-01", "2024-12-31", true
            )
        );
        assertEquals("SIREN not found", exception.getMessage());
    }

    @Test
    void whenSuffixeAndSiretAreProvided() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        when(sirenService.findBySiern("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));

        var exception = assertThrows(AlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                "123456789", "12345678901234", "R123", "MP123", "Suffixe",
                "2024-01-01", "2024-12-31", true
            )
        );
        assertEquals("Suffixe and SIRET are mutually exclusive", exception.getMessage());
    }


    @Test
    void whenRoutingCodeIsPresentWithoutSiret() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID((long)1);
        SiretDTO mocksiretDTO = new SiretDTO();
        mocksiretDTO.setFkSiretSiren(mockSirenDTO);
        mocksiretDTO.setInstanceID((long)1);
        RoutingCodeDTO mockroutingCodeDTO = new RoutingCodeDTO();
        mockroutingCodeDTO.setFkRoutingCodeSiret(mocksiretDTO);

        when(sirenService.findBySiern("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findBySiret("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockroutingCodeDTO));

        var exception = assertThrows(AlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                "123456789", null, "R123", "MP123", null,
                "2024-01-01", "2024-12-31", true
            )
        );
        assertEquals("Routing Code cannot be present without SIRET", exception.getMessage());
    }

    @Test
    void whenBeginDateIsAfterEndDate() {

        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID((long)1);
        SiretDTO mocksiretDTO = new SiretDTO();
        mocksiretDTO.setFkSiretSiren(mockSirenDTO);
        mocksiretDTO.setInstanceID((long)1);
        RoutingCodeDTO mockroutingCodeDTO = new RoutingCodeDTO();
        mockroutingCodeDTO.setFkRoutingCodeSiret(mocksiretDTO);

        when(sirenService.findBySiern("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findBySiret("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockroutingCodeDTO));
        var exception = assertThrows(AlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                "123456789", "12345678901234", "R123", "MP123", null,
                "2024-12-31", "2024-01-01", true
            )
        );
        assertEquals("Begin date must be before the end date", exception.getMessage());
    }

    @Test
    void whenAddressLineIsNotUniqueForPeriod() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID((long)1);
        SiretDTO mocksiretDTO = new SiretDTO();
        mocksiretDTO.setFkSiretSiren(mockSirenDTO);
        mocksiretDTO.setInstanceID((long)1);
        RoutingCodeDTO mockroutingCodeDTO = new RoutingCodeDTO();
        mockroutingCodeDTO.setFkRoutingCodeSiret(mocksiretDTO);

        when(sirenService.findBySiern("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findBySiret("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockroutingCodeDTO));
        when(addressLineRepository.isUniqueForPeriod(any(), any(), any(), any(), any(), any(), any())).thenReturn(false);

        var exception = assertThrows(AlertException.class, () ->
            addressLineServiceImpl.validateRequestForAdresseLine(
                "123456789", "12345678901234", "R123", "MP123", null,
                "2024-01-01", "2024-12-31", true
            )
        );
        assertEquals("Address line must be unique for the given period and combination", exception.getMessage());
    }
}
