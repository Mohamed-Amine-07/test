package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.service.VersionService;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
import com.generix.legalreferential.shared.OpenApiGroup;
import java.time.LocalDateTime;
import java.time.ZoneId;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.info.BuildProperties;
import org.springframework.stereotype.Service;

@Service
public class VersionServiceImpl implements VersionService {

    private final BuildProperties buildProperties; // From Spring Boot Actuator

    VersionServiceImpl(BuildProperties buildProperties) {
        this.buildProperties = buildProperties;
    }

    @Override
    public VersionDTO getVersion(OpenApiGroup openApiGroup) {
        VersionDTO versionDTO = new VersionDTO();

        versionDTO.setApiVersion(openApiGroup.getVersion());

        versionDTO.setBuildVersion(buildProperties.getVersion());
        if (buildProperties.getTime() != null) {
            versionDTO.setBuildDate(LocalDateTime.ofInstant(buildProperties.getTime(), ZoneId.systemDefault()));
        }
        String buildNumber = StringUtils.isNotEmpty(System.getenv("build.number")) ? System.getenv("build.number") : "UNKNOWN";
        versionDTO.setBuildNumber(buildNumber);

        return versionDTO;
    }
}
