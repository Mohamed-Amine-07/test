package com.generix.legalreferential.web.rest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.impl.AddressLineServiceImpl;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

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

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void whenSirenIsMissing() {
        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    null,
                    "12345678901234",
                    "R123",
                    "P123",
                    null,
                    "2024-01-01",
                    "2024-12-31",
                    true
                )
        );
        assertEquals("Le siren est obligatoire.", exception.getMessage());
    }

    @Test
    void whenMatriculePlateformeIsMissing() {
        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    "12345678901234",
                    "R123",
                    null,
                    "Suffixe",
                    "2024-01-01",
                    "2024-12-31",
                    true
                )
        );
        assertEquals("Le matriculePlatforme est obligatoire.", exception.getMessage());
    }

    @Test
    void whenSirenNotFound() {
        PlatformDTO mockPlatform = new PlatformDTO();
        when(sirenService.findBySirenLatest("123456789")).thenReturn(Optional.empty());
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    "12345678901234",
                    "R123",
                    "MP123",
                    "Suffixe",
                    "2024-01-01",
                    "2024-12-31",
                    true
                )
        );
        assertEquals("siren non trouvé", exception.getMessage());
    }

    @Test
    void whenSuffixeAndSiretAreProvided() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        when(sirenService.findBySirenLatest("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));

        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    "12345678901234",
                    "R123",
                    "MP123",
                    "Suffixe",
                    "2024-01-01",
                    "2024-12-31",
                    true
                )
        );
        assertEquals("Le suffixe et le SIRET sont mutuellement exclusifs", exception.getMessage());
    }

    @Test
    void whenRoutingCodeIsPresentWithoutSiret() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID((long) 1);
        SiretDTO mocksiretDTO = new SiretDTO();
        mocksiretDTO.setFkSiretSiren(mockSirenDTO);
        mocksiretDTO.setInstanceID((long) 1);
        RoutingCodeDTO mockroutingCodeDTO = new RoutingCodeDTO();
        mockroutingCodeDTO.setFkRoutingCodeSiret(mocksiretDTO);

        when(sirenService.findBySirenLatest("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findBySiretLatest("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockroutingCodeDTO));

        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    null,
                    "R123",
                    "MP123",
                    null,
                    "2024-01-01",
                    "2024-12-31",
                    true
                )
        );
        assertEquals("Le code de routage ne peut pas être présent sans SIRET", exception.getMessage());
    }

    @Test
    void whenBeginDateIsAfterEndDate() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID((long) 1);
        SiretDTO mocksiretDTO = new SiretDTO();
        mocksiretDTO.setFkSiretSiren(mockSirenDTO);
        mocksiretDTO.setInstanceID((long) 1);
        RoutingCodeDTO mockroutingCodeDTO = new RoutingCodeDTO();
        mockroutingCodeDTO.setFkRoutingCodeSiret(mocksiretDTO);

        when(sirenService.findBySirenLatest("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findBySiretLatest("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockroutingCodeDTO));
        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    "12345678901234",
                    "R123",
                    "MP123",
                    null,
                    "2024-12-31",
                    "2024-01-01",
                    true
                )
        );
        assertEquals("La date de début doit être antérieure à la date de fin", exception.getMessage());
    }

    @Test
    void whenAddressLineIsNotUniqueForPeriod() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID((long) 1);
        SiretDTO mocksiretDTO = new SiretDTO();
        mocksiretDTO.setFkSiretSiren(mockSirenDTO);
        mocksiretDTO.setInstanceID((long) 1);
        RoutingCodeDTO mockroutingCodeDTO = new RoutingCodeDTO();
        mockroutingCodeDTO.setFkRoutingCodeSiret(mocksiretDTO);

        when(sirenService.findBySirenLatest("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findBySiretLatest("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockroutingCodeDTO));
        when(addressLineServiceImpl.isUniqueForPeriod(any(), any(), any(), any(), any(), any(), any())).thenReturn(false);

        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    "12345678901234",
                    "R123",
                    "MP123",
                    null,
                    "2024-01-01",
                    "2024-12-31",
                    true
                )
        );
        assertEquals("La ligne d'adresse doit être unique pour la période et la combinaison données", exception.getMessage());
    }
}
