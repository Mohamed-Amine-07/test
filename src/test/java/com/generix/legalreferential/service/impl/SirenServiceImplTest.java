package com.generix.legalreferential.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.repository.*;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.SirenMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireSirenMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestSirenMapper;
import java.util.Optional;
import org.junit.jupiter.api.*;
import org.mockito.*;

public class SirenServiceImplTest {

    @InjectMocks
    private SirenServiceImpl sirenService;

    @Mock
    private SirenRepository sirenRepository;

    @Mock
    private SirenMapper sirenMapper;

    @Mock
    private AnnuaireSirenMapper annuaireSirenMapper;

    @Mock
    private RequestSirenMapper requestSirenMapper;

    @Mock
    private AddressLineRepository addressLineRepository;

    @Mock
    private SiretRepository siretRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testUpdateSirenFromFlux14_WithMotifC_ShouldSave() {
        RequestFlux14SirenDTO request = new RequestFlux14SirenDTO();
        request.setMotif(Motif.C);
        request.setSiren("123456789");
        request.setIdInstance(1L);

        SirenDTO dto = new SirenDTO();
        dto.setSiren("123456789");
        dto.setInstanceID(1L);

        when(requestSirenMapper.toSirenDTO(request)).thenReturn(dto);
        when(sirenRepository.findBySiren("123456789")).thenReturn(Optional.empty());
        when(sirenMapper.toEntity(dto)).thenReturn(new Siren());
        when(sirenRepository.save(any())).thenReturn(new Siren());
        when(sirenMapper.toDto(any(Siren.class))).thenReturn(dto);

        SirenDTO result = sirenService.updateSirenFromFlux14(request);

        assertNotNull(result);
        assertEquals("123456789", result.getSiren());
    }

    @Test
    void testUpdateSirenFromFlux14_WithMotifS_ShouldDelete() {
        RequestFlux14SirenDTO request = new RequestFlux14SirenDTO();
        request.setMotif(Motif.S);
        request.setSiren("123456789");
        request.setIdInstance(1L);

        SirenDTO dto = new SirenDTO();
        dto.setSiren("123456789");
        dto.setInstanceID(1L);

        when(sirenRepository.findById(1L)).thenReturn(Optional.of(new Siren()));
        when(sirenMapper.toDto(any(Siren.class))).thenReturn(dto);
        when(requestSirenMapper.toSirenDTO(request)).thenReturn(dto);

        SirenDTO result = sirenService.updateSirenFromFlux14(request);

        assertNull(result);
        verify(sirenRepository).deleteById(1L);
    }

    @Test
    void testUpdateSirenFromFlux14_WithMotifS_ButNotFound_ShouldLogAndReturn() {
        RequestFlux14SirenDTO request = new RequestFlux14SirenDTO();
        request.setMotif(Motif.S);
        request.setSiren("123456789");
        request.setIdInstance(1L);

        SirenDTO dto = new SirenDTO();
        dto.setSiren("123456789");
        dto.setInstanceID(1L);

        when(sirenRepository.findById(1L)).thenReturn(Optional.of(new Siren()));
        when(sirenMapper.toDto(any(Siren.class))).thenReturn(dto);
        when(requestSirenMapper.toSirenDTO(request)).thenReturn(dto);
        when(sirenRepository.findById(1L)).thenReturn(Optional.empty()); // cas "not found"

        // Should not throw exception, just log and return null
        SirenDTO result = sirenService.updateSirenFromFlux14(request);
        assertNull(result); // Should return null for deletion operations
        verify(sirenRepository, never()).deleteById(any()); // Should not attempt deletion
    }

    @Test
    void testUpdateSirenFromFlux14_WithMotifP_ShouldUpdate() {
        RequestFlux14SirenDTO request = new RequestFlux14SirenDTO();
        request.setMotif(Motif.P);
        request.setSiren("123456789");
        request.setIdInstance(1L);

        SirenDTO dto = new SirenDTO();
        dto.setSiren("123456789");
        dto.setInstanceID(1L);

        when(requestSirenMapper.toSirenDTO(request)).thenReturn(dto);
        when(sirenRepository.findBySiren("123456789")).thenReturn(Optional.empty());
        when(sirenMapper.toEntity(dto)).thenReturn(new Siren());
        when(sirenRepository.save(any())).thenReturn(new Siren());
        when(sirenMapper.toDto(any(Siren.class))).thenReturn(dto);

        SirenDTO result = sirenService.updateSirenFromFlux14(request);

        assertNotNull(result);
        assertEquals("123456789", result.getSiren());
    }
}
