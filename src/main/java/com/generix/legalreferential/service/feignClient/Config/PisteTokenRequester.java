package com.generix.legalreferential.service.feignClient.Config;

import com.generix.legalreferential.service.dto.TokenResponse;

public interface PisteTokenRequester {

    public TokenResponse getPisteToken();
}
