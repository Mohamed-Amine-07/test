package com.generix.legalreferential.service.version;

import com.generix.legalreferential.service.dto.custom.VersionDTO;
import com.generix.legalreferential.shared.OpenApiGroup;

public interface VersionService {
    VersionDTO getVersion(OpenApiGroup groupName);
}
