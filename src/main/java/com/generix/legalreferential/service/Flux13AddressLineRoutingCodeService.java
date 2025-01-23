package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeRequestDTO;

public interface Flux13AddressLineRoutingCodeService {
    TrackingDTO createMultipleRoutingCodesAddressLine(
        AddressLineRoutingCodeRequestDTO addressLineRoutingCodeRequestDTO,
        String sirenDemandeur
    ) throws Exception;
}
