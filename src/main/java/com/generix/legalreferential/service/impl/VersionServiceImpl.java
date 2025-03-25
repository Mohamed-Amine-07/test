package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.config.OpenApiGroup;
import com.generix.legalreferential.service.VersionService;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.info.BuildProperties;
import org.springframework.core.io.ClassPathResource;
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
        String buildNumber = StringUtils.isNotEmpty(System.getenv("build.number"))
            ? System.getenv("build.number")
            : buildProperties.get("build.number");
        versionDTO.setBuildNumber(buildNumber);

        return versionDTO;
    }
}
