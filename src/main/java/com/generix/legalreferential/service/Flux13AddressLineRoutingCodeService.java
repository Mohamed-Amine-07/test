package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.Flux13AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.Flux13AddressLineRoutingCodeResponseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Flux13AddressLineRoutingCodeService {
    Flux13AddressLineRoutingCodeResponseDTO creaeMultipleRoutingCodesAddressLine(
        Flux13AddressLineRoutingCodeRequestDTO flux13AddressLineRoutingCodeRequestDTO,
        List<String> rattachements
    );
}
