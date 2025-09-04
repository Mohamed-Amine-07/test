package com.generix.legalreferential.service.cache;

import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.version.RoutingCodeService;
import com.generix.legalreferential.service.version.SiretService;
import com.generix.legalreferential.service.version.PlatformService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Service for cached lookups to improve performance
 */
@Service
public class CachedLookupService {

    private static final Logger log = LoggerFactory.getLogger(CachedLookupService.class);

    private final RoutingCodeService routingCodeService;
    private final SiretService siretService;
    private final PlatformService platformService;

    public CachedLookupService(
        RoutingCodeService routingCodeService,
        SiretService siretService,
        PlatformService platformService
    ) {
        this.routingCodeService = routingCodeService;
        this.siretService = siretService;
        this.platformService = platformService;
    }

    @Cacheable(value = "routingCodeLookup", key = "#routingCodeID + '_' + #siret")
    public Optional<RoutingCodeDTO> findRoutingCodeByIdAndSiret(String routingCodeID, String siret) {
        log.debug("Cache miss for routing code lookup: {} - {}", routingCodeID, siret);
        return routingCodeService.findByRoutingCodeIDAndSiret(routingCodeID, siret);
    }

    @Cacheable(value = "siretLookup", key = "#siret")
    public Optional<SiretDTO> findLatestActiveSiret(String siret) {
        log.debug("Cache miss for siret lookup: {}", siret);
        return siretService.findLatestActiveSiret(siret);
    }

    @Cacheable(value = "platformLookup", key = "#matricule")
    public Optional<PlatformDTO> findPlatformByMatricule(String matricule) {
        log.debug("Cache miss for platform lookup: {}", matricule);
        return platformService.findByMatricule(matricule);
    }
}
