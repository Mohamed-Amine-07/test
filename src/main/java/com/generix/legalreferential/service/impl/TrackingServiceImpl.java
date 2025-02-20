package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.Tracking;
import com.generix.legalreferential.repository.TrackingRepository;
import com.generix.legalreferential.service.TrackingService;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.mapper.TrackingMapper;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Tracking}.
 */
@Service
@Transactional
public class TrackingServiceImpl implements TrackingService {

    private final Logger log = LoggerFactory.getLogger(TrackingServiceImpl.class);

    private final TrackingRepository trackingRepository;

    private final TrackingMapper trackingMapper;

    public TrackingServiceImpl(TrackingRepository trackingRepository, TrackingMapper trackingMapper) {
        this.trackingRepository = trackingRepository;
        this.trackingMapper = trackingMapper;
    }

    @Override
    public TrackingDTO save(TrackingDTO trackingDTO) {
        log.debug("Request to save Tracking : {}", trackingDTO);
        Tracking tracking = trackingMapper.toEntity(trackingDTO);
        tracking = trackingRepository.save(tracking);
        return trackingMapper.toDto(tracking);
    }

    @Override
    public TrackingDTO update(TrackingDTO trackingDTO) {
        log.debug("Request to update Tracking : {}", trackingDTO);
        Tracking tracking = trackingMapper.toEntity(trackingDTO);
        tracking = trackingRepository.save(tracking);
        return trackingMapper.toDto(tracking);
    }

    @Override
    public Optional<TrackingDTO> partialUpdate(TrackingDTO trackingDTO) {
        log.debug("Request to partially update Tracking : {}", trackingDTO);

        return trackingRepository
            .findById(trackingDTO.getRequestId())
            .map(existingTracking -> {
                trackingMapper.partialUpdate(existingTracking, trackingDTO);

                return existingTracking;
            })
            .map(trackingRepository::save)
            .map(trackingMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TrackingDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Trackings");
        return trackingRepository.findAll(pageable).map(trackingMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TrackingDTO> findOne(UUID id) {
        log.debug("Request to get Tracking : {}", id);
        return trackingRepository.findById(id).map(trackingMapper::toDto);
    }

    @Override
    public void delete(UUID id) {
        log.debug("Request to delete Tracking : {}", id);
        trackingRepository.deleteById(id);
    }

    @Override
    public List<TrackingDTO> findBySirenAndRequestDateBetween(String siren, LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("Request to get Trackings by siren {} and requestDate between {} and {}.", siren, startDate, endDate);
        List<Tracking> trackings = trackingRepository.findByRequesterSirenAndRequestDateBetween(siren, startDate, endDate);
        return trackingMapper.toDto(trackings);
    }
}
