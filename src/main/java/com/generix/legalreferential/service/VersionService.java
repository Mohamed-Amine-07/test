package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.VersionDTO;
import com.generix.legalreferential.shared.OpenApiGroup;

public interface VersionService {
    VersionDTO getVersion(OpenApiGroup groupName);
}
