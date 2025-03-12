package com.generix.legalreferential.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.generix.legalreferential.service.dto.custom.AppHealthDTO;

public interface ManagementService {
    AppHealthDTO healthCheck() throws Exception;
}
