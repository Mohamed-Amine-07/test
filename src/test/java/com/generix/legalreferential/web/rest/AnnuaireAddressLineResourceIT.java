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
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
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
        assertEquals("Le siren est obligatoire.", exception.getTitle());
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
        assertEquals("Le matriculePlatforme est obligatoire.", exception.getTitle());
    }

    @Test
    void whenSirenNotFound() {
        PlatformDTO mockPlatform = new PlatformDTO();
        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.empty());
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
        assertEquals("siren non trouvé", exception.getTitle());
    }

    @Test
    void whenSuffixeAndSiretAreProvided() {
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(mockSirenDTO));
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
        assertEquals("Le suffixe et le SIRET sont mutuellement exclusifs", exception.getTitle());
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

        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findLatestActiveSiret("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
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
        assertEquals("Le code de routage ne peut pas être présent sans SIRET", exception.getTitle());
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

        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findLatestActiveSiret("12345678901234")).thenReturn(Optional.of(mocksiretDTO));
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
        assertEquals("La date de début doit être antérieure à la date de fin", exception.getTitle());
    }

    @Test
    void whenAddressLineIsNotUniqueForPeriod() {
        // Mock objects
        PlatformDTO mockPlatform = new PlatformDTO();
        SirenDTO mockSirenDTO = new SirenDTO();
        mockSirenDTO.setSiren("123456789");
        mockSirenDTO.setInstanceID(1L);

        SiretDTO mockSiretDTO = new SiretDTO();
        mockSiretDTO.setFkSiretSiren(mockSirenDTO);
        mockSiretDTO.setInstanceID(1L);

        RoutingCodeDTO mockRoutingCodeDTO = new RoutingCodeDTO();
        mockRoutingCodeDTO.setFkRoutingCodeSiret(mockSiretDTO);

        // Mocked services behavior
        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(mockSirenDTO));
        when(platformService.findByMatricule("MP123")).thenReturn(Optional.of(mockPlatform));
        when(siretService.findLatestActiveSiret("12345678901234")).thenReturn(Optional.of(mockSiretDTO));
        when(routingCodeService.findByRoutingCodeID("R123")).thenReturn(Optional.of(mockRoutingCodeDTO));
        List<Long> mockInstanceIds = Arrays.asList(1L, 2L, 3L);
        when(
            addressLineRepository.findMatchingInstanceIds(
                eq("123456789"),
                isNull(),
                eq(null),
                eq(null),
                eq(LocalDate.of(2024, 1, 1)),
                eq(LocalDate.of(2024, 12, 31)),
                eq("MP123")
            )
        )
            .thenReturn(mockInstanceIds);

        assertFalse(
            addressLineServiceImpl.isUniqueForPeriod(
                "123456789",
                null,
                null,
                null,
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 12, 31),
                "MP123"
            )
        );

        var exception = assertThrows(
            AnnuaireException.class,
            () ->
                addressLineServiceImpl.validateRequestForAdresseLine(
                    "123456789",
                    null,
                    null,
                    "MP123",
                    null,
                    LocalDate.of(2024, 1, 1).toString(),
                    LocalDate.of(2024, 12, 31).toString(),
                    true
                )
        );
        assertEquals("La ligne d'adresse doit être unique pour la période et la combinaison données", exception.getTitle());
    }
}
