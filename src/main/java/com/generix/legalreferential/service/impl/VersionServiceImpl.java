package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.config.OpenApiConfiguration;
import com.generix.legalreferential.config.OpenApiGroup;
import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.service.VersionService;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class VersionServiceImpl implements VersionService {

    @Override
    public VersionDTO getVersion(OpenApiGroup openApiGroup) throws IOException {
        VersionDTO versionDTO = new VersionDTO();

        versionDTO.setApiVersion(openApiGroup.getVersion());

        Attributes buildAttributes = this.getBuildVersion();
        if (buildAttributes != null && !buildAttributes.isEmpty()) {
            if (buildAttributes.containsKey("Implementation-Version")) {
                versionDTO.setBuildVersion(buildAttributes.getValue("Implementation-Version"));
            }
            if (buildAttributes.containsKey("Build-Time")) {
                versionDTO.setBuildDate(LocalDateTime.parse(buildAttributes.getValue("Build-Time")));
            }
        }
        return versionDTO;
    }

    public Attributes getBuildVersion() throws IOException {
        ClassPathResource classPathResource = new ClassPathResource("META-INF/MANIFEST.MF");
        try (InputStream inputStream = classPathResource.getInputStream()) {
            Manifest manifest = new Manifest(inputStream);
            return manifest.getMainAttributes();
        }
    }
}
