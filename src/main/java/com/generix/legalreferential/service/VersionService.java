package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.VersionDTO;
import java.io.IOException;

public interface VersionService {
    VersionDTO getVersion(String groupName) throws IOException;
}
