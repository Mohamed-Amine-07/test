package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.flux13.Flux13AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.Flux13AddressLineRoutingCodeResponseDTO;
import java.util.List;

public interface Flux13AddressLineRoutingCodeService {
    Flux13AddressLineRoutingCodeResponseDTO creaeMultipleRoutingCodesAddressLine(
        Flux13AddressLineRoutingCodeRequestDTO flux13AddressLineRoutingCodeRequestDTO,
        List<String> rattachements
    );
}
