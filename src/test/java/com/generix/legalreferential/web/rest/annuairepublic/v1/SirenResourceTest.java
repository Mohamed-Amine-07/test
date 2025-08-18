package com.generix.legalreferential.web.rest.annuairepublic.v1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.criteria.SirenCriteria;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.version.SirenQueryService;
import com.generix.legalreferential.service.version.SirenService;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import com.generix.legalreferential.web.rest.ressource.SirenResource;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class SirenResourceTest {

  @Mock
  private SirenService sirenService;
  @Mock
  private SirenRepository sirenRepository;
  @Mock
  private SirenQueryService sirenQueryService;

  @InjectMocks
  private SirenResource sirenResource;

  private SirenDTO sirenDTO;

  @BeforeEach
  void setUp() {
    sirenDTO = new SirenDTO();
    sirenDTO.setInstanceID(1L);
    sirenDTO.setSiren("123456789");
  }

  @Test
  void createSiren_shouldReturnCreated() throws URISyntaxException {
    when(sirenService.save(eq(sirenDTO))).thenReturn(sirenDTO);
    ResponseEntity<SirenDTO> response = sirenResource.createSiren(sirenDTO);
    assertEquals(201, response.getStatusCodeValue());
    assertEquals("123456789", response.getBody().getSiren());
  }

  @Test
  void createSiren_shouldThrowWhenNoId() {
    sirenDTO.setInstanceID(null);
    assertThrows(BadRequestAlertException.class, () -> sirenResource.createSiren(sirenDTO));
  }

  @Test
  void updateSiren_shouldReturnOk() throws URISyntaxException {
    when(sirenRepository.existsById(eq(1L))).thenReturn(true);
    when(sirenService.update(eq(sirenDTO))).thenReturn(sirenDTO);
    ResponseEntity<SirenDTO> response = sirenResource.updateSiren(1L, sirenDTO);
    assertEquals(200, response.getStatusCodeValue());
    assertEquals("123456789", response.getBody().getSiren());
  }

  @Test
  void updateSiren_shouldThrowWhenIdNotEqual() {
    assertThrows(BadRequestAlertException.class, () -> sirenResource.updateSiren(2L, sirenDTO));
  }

  @Test
  void updateSiren_shouldThrowWhenEntityNotFound() {
    when(sirenRepository.existsById(eq(1L))).thenReturn(false);
    assertThrows(BadRequestAlertException.class, () -> sirenResource.updateSiren(1L, sirenDTO));
  }

  @Test
  void partialUpdateSiren_shouldReturnOk() throws URISyntaxException {
    when(sirenRepository.existsById(eq(1L))).thenReturn(true);
    when(sirenService.partialUpdate(eq(sirenDTO))).thenReturn(Optional.of(sirenDTO));
    ResponseEntity<SirenDTO> response = sirenResource.partialUpdateSiren(1L, sirenDTO);
    assertEquals(200, response.getStatusCodeValue());
  }

  @Test
  void getAllSirens_shouldReturnPage() {
    MockHttpServletRequest request = new MockHttpServletRequest();
    RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));

    Page<SirenDTO> page = new PageImpl<>(List.of(sirenDTO));
    when(sirenQueryService.findByCriteria(eq(new SirenCriteria()), eq(PageRequest.of(0, 20))))
        .thenReturn(page);

    ResponseEntity<List<SirenDTO>> response = sirenResource.getAllSirens(new SirenCriteria(), PageRequest.of(0, 20));
    assertEquals(200, response.getStatusCodeValue());
    assertEquals(1, response.getBody().size());
  }


  @Test
  void countSirens_shouldReturnCount() {
    when(sirenQueryService.countByCriteria(eq(new SirenCriteria()))).thenReturn(5L);
    ResponseEntity<Long> response = sirenResource.countSirens(new SirenCriteria());
    assertEquals(200, response.getStatusCodeValue());
    assertEquals(5L, response.getBody());
  }

  @Test
  void getSiren_shouldReturnOk() {
    when(sirenService.findOne(eq(1L))).thenReturn(Optional.of(sirenDTO));
    ResponseEntity<SirenDTO> response = sirenResource.getSiren(1L);
    assertEquals(200, response.getStatusCodeValue());
    assertEquals("123456789", response.getBody().getSiren());
  }

  @Test
  void getSiren_shouldReturnNotFound() {
    when(sirenService.findOne(eq(99L))).thenReturn(Optional.empty());

    ResponseStatusException exception = assertThrows(ResponseStatusException.class,
        () -> sirenResource.getSiren(99L));

    assertEquals(404, exception.getStatusCode().value());
  }


  @Test
  void deleteSiren_shouldReturnNoContent() {
    doNothing().when(sirenService).delete(eq(1L));
    ResponseEntity<Void> response = sirenResource.deleteSiren(1L);
    assertEquals(204, response.getStatusCodeValue());
    verify(sirenService, times(1)).delete(eq(1L));
  }
}
