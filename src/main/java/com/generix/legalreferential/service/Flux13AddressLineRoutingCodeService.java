package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeResponseDTO;
import java.util.List;

public interface Flux13AddressLineRoutingCodeService {
    AddressLineRoutingCodeResponseDTO creaeMultipleRoutingCodesAddressLine(
        AddressLineRoutingCodeRequestDTO addressLineRoutingCodeRequestDTO,
        List<String> rattachements
    ) throws Exception;
}
