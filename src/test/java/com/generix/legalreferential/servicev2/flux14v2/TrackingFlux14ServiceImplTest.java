package com.generix.legalreferential.servicev2.flux14v2;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.domain.TrackingFlux14;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.repository.TrackingFlux14Repository;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.mapper.TrackingFlux14Mapper;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for the {@link TrackingFlux14ServiceImpl}.
 */
@ExtendWith(MockitoExtension.class)
class TrackingFlux14ServiceImplTest {

    @Mock
    private TrackingFlux14Repository trackingFlux14Repository;

    @Mock
    private TrackingFlux14Mapper mapper;

    @InjectMocks
    private TrackingFlux14ServiceImpl trackingFlux14Service;

    private TrackingFlux14Request validRequest;
    private TrackingFlux14 validEntity;
    private TrackingFlux14 savedEntity;

    @BeforeEach
    void setUp() {
        // Create valid request
        validRequest = createValidRequest();

        // Create valid entity
        validEntity = createValidEntity();

        // Create saved entity with ID
        savedEntity = createValidEntity();
        savedEntity.setId(1L);
    }

    @Test
    void save_WithValidRequest_ShouldSaveSuccessfully() {
        // Given
        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);

        ArgumentCaptor<TrackingFlux14> entityCaptor = ArgumentCaptor.forClass(TrackingFlux14.class);
        verify(trackingFlux14Repository).save(entityCaptor.capture());

        TrackingFlux14 capturedEntity = entityCaptor.getValue();
        assertThat(capturedEntity.getHorodateProduction()).isEqualTo(validRequest.getHorodateProduction());
        assertThat(capturedEntity.getDateDebutIntegration()).isEqualTo(validRequest.getDateDebutIntegration());
        assertThat(capturedEntity.getDateFinIntegration()).isEqualTo(validRequest.getDateFinIntegration());
        assertThat(capturedEntity.getTypeFlux()).isEqualTo(com.generix.legalreferential.dtov2.flux14v2.Flux14Type.FULL);
        assertThat(capturedEntity.getStatut()).isEqualTo(com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Status.TOTAL);
    }

    // ========== NULL VALIDATION TESTS ==========

    @Test
    void save_WithNullRequest_ShouldThrowException() {
        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(null))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("REQUEST_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullHorodateProduction_ShouldThrowException() {
        // Given
        validRequest.setHorodateProduction(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("HORODATE_PRODUCTION_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullDateDebutIntegration_ShouldThrowException() {
        // Given
        validRequest.setDateDebutIntegration(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("DATE_DEBUT_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullDateFinIntegration_ShouldThrowException() {
        // Given
        validRequest.setDateFinIntegration(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("DATE_FIN_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullTypeFlux_ShouldThrowException() {
        // Given
        validRequest.setTypeFlux(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("TYPE_FLUX_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullResult_ShouldThrowException() {
        // Given
        validRequest.setResult(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("RESULT_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullStatut_ShouldThrowException() {
        // Given
        validRequest.getResult().setStatut(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("STATUT_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    // ========== MANDATORY FIELD VALIDATION TESTS ==========

    @Test
    void save_WithNullSiren_ShouldThrowException() {
        // Given
        validRequest.getResult().setSiren(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("SIREN_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullSiret_ShouldThrowException() {
        // Given
        validRequest.getResult().setSiret(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("SIRET_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullCodeRoutage_ShouldThrowException() {
        // Given
        validRequest.getResult().setCodeRoutage(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("CODE_ROUTAGE_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullLigneAdressage_ShouldThrowException() {
        // Given
        validRequest.getResult().setLigneAdressage(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("LIGNE_ADRESSAGE_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullPdp_ShouldThrowException() {
        // Given
        validRequest.getResult().setPdp(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("PDP_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullTotal_ShouldThrowException() {
        // Given
        validRequest.getResult().setTotal(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("TOTAL_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNullErrors_ShouldThrowException() {
        // Given
        validRequest.getResult().setErrors(null);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("ERRORS_NULL");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    // ========== NEGATIVE VALUE VALIDATION TESTS ==========

    @Test
    void save_WithNegativeSirenCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setSiren(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("SIREN_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNegativeSiretCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setSiret(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("SIRET_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNegativeCodeRoutageCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setCodeRoutage(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("CODE_ROUTAGE_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNegativeLigneAdressageCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setLigneAdressage(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("LIGNE_ADRESSAGE_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNegativePdpCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setPdp(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("PDP_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNegativeTotalCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setTotal(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("TOTAL_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithNegativeErrorsCount_ShouldThrowException() {
        // Given
        validRequest.getResult().setErrors(-1);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("ERRORS_NEGATIVE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    // ========== BUSINESS RULE VALIDATION TESTS ==========

    @Test
    void save_WithInvalidDateRange_ShouldThrowException() {
        // Given
        validRequest.setDateDebutIntegration(LocalDateTime.of(2024, 1, 15, 10, 0));
        validRequest.setDateFinIntegration(LocalDateTime.of(2024, 1, 10, 9, 0)); // Before start date

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("INVALID_DATE_RANGE");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithTotalStatusAndErrors_ShouldThrowException() {
        // Given
        validRequest.getResult().setStatut(TrackingFlux14Status.TOTAL);
        validRequest.getResult().setErrors(5); // Should be 0 for TOTAL status

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("TOTAL_WITH_ERRORS");

        verifyNoInteractions(mapper);
        verifyNoInteractions(trackingFlux14Repository);
    }

    // ========== SUCCESS SCENARIOS ==========

    @Test
    void save_WithPartielStatusAndErrors_ShouldSaveSuccessfully() {
        // Given
        validRequest.getResult().setStatut(TrackingFlux14Status.PARTIEL);
        validRequest.getResult().setErrors(5); // Valid for PARTIEL status

        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    @Test
    void save_WithZeroCounts_ShouldSaveSuccessfully() {
        // Given
        TrackingFlux14Result result = new TrackingFlux14Result();
        result.setStatut(TrackingFlux14Status.TOTAL);
        result.setSiren(0);
        result.setSiret(0);
        result.setCodeRoutage(0);
        result.setLigneAdressage(0);
        result.setPdp(0);
        result.setTotal(0);
        result.setErrors(0);
        validRequest.setResult(result);

        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    @Test
    void save_WithDifferentielType_ShouldSaveSuccessfully() {
        // Given
        validRequest.setTypeFlux(Flux14Type.DIFFERENTIEL);

        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    @Test
    void save_WithSameStartAndEndDate_ShouldSaveSuccessfully() {
        // Given
        LocalDateTime sameDateTime = LocalDateTime.of(2024, 1, 10, 10, 0);
        validRequest.setDateDebutIntegration(sameDateTime);
        validRequest.setDateFinIntegration(sameDateTime);

        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    // ========== EXCEPTION HANDLING TESTS ==========

    @Test
    void save_WithMapperThrowingException_ShouldPropagateException() {
        // Given
        RuntimeException mapperException = new RuntimeException("Mapper error");
        when(mapper.toEntity(validRequest)).thenThrow(mapperException);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest)).isInstanceOf(RuntimeException.class).hasMessage("Mapper error");

        verify(mapper).toEntity(validRequest);
        verifyNoInteractions(trackingFlux14Repository);
    }

    @Test
    void save_WithRepositoryThrowingException_ShouldPropagateException() {
        // Given
        RuntimeException repositoryException = new RuntimeException("Repository error");
        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenThrow(repositoryException);

        // When & Then
        assertThatThrownBy(() -> trackingFlux14Service.save(validRequest))
            .isInstanceOf(RuntimeException.class)
            .hasMessage("Repository error");

        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    // ========== EDGE CASES ==========

    @Test
    void save_WithLargeCounts_ShouldSaveSuccessfully() {
        // Given
        TrackingFlux14Result result = new TrackingFlux14Result();
        result.setStatut(TrackingFlux14Status.PARTIEL);
        result.setSiren(Integer.MAX_VALUE);
        result.setSiret(Integer.MAX_VALUE);
        result.setCodeRoutage(Integer.MAX_VALUE);
        result.setLigneAdressage(Integer.MAX_VALUE);
        result.setPdp(Integer.MAX_VALUE);
        result.setTotal(Integer.MAX_VALUE);
        result.setErrors(Integer.MAX_VALUE);
        validRequest.setResult(result);

        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    @Test
    void save_WithValidDateRange_ShouldSaveSuccessfully() {
        // Given
        validRequest.setDateDebutIntegration(LocalDateTime.of(2024, 1, 1, 9, 0));
        validRequest.setDateFinIntegration(LocalDateTime.of(2024, 1, 31, 17, 30));

        when(mapper.toEntity(validRequest)).thenReturn(validEntity);
        when(trackingFlux14Repository.save(validEntity)).thenReturn(savedEntity);

        // When
        trackingFlux14Service.save(validRequest);

        // Then
        verify(mapper).toEntity(validRequest);
        verify(trackingFlux14Repository).save(validEntity);
    }

    // Helper methods
    private TrackingFlux14Request createValidRequest() {
        TrackingFlux14Request request = new TrackingFlux14Request();
        request.setHorodateProduction(LocalDate.of(2024, 1, 10));
        request.setDateDebutIntegration(LocalDateTime.of(2024, 1, 10, 9, 0));
        request.setDateFinIntegration(LocalDateTime.of(2024, 1, 15, 17, 30));
        request.setTypeFlux(Flux14Type.FULL);

        TrackingFlux14Result result = new TrackingFlux14Result();
        result.setStatut(TrackingFlux14Status.TOTAL);
        result.setSiren(100);
        result.setSiret(200);
        result.setCodeRoutage(50);
        result.setLigneAdressage(75);
        result.setPdp(25);
        result.setTotal(450);
        result.setErrors(0);
        request.setResult(result);

        return request;
    }

    private TrackingFlux14 createValidEntity() {
        TrackingFlux14 entity = new TrackingFlux14();
        entity.setHorodateProduction(LocalDate.of(2024, 1, 10));
        entity.setDateDebutIntegration(LocalDateTime.of(2024, 1, 10, 9, 0));
        entity.setDateFinIntegration(LocalDateTime.of(2024, 1, 15, 17, 30));
        entity.setTypeFlux(com.generix.legalreferential.dtov2.flux14v2.Flux14Type.FULL);
        entity.setStatut(com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Status.TOTAL);
        entity.setSirenCount(100);
        entity.setSiretCount(200);
        entity.setCodeRoutageCount(50);
        entity.setLigneAdressageCount(75);
        entity.setPdpCount(25);
        entity.setTotalCount(450);
        entity.setErrorsCount(0);
        return entity;
    }
}
