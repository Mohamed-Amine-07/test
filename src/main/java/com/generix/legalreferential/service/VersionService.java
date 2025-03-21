package com.generix.legalreferential.service;

import com.generix.legalreferential.config.OpenApiGroup;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
import java.io.IOException;

public interface VersionService {
    VersionDTO getVersion(OpenApiGroup groupName) throws IOException;
}
