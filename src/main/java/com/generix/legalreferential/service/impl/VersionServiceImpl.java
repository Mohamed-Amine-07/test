package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.config.Constants.LEGALREF_CUSTOMER;

import com.generix.legalreferential.config.OpenApiConfiguration;
import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.service.VersionService;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
import io.vavr.collection.Array;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class VersionServiceImpl implements VersionService {

    @Override
    public VersionDTO getVersion(String groupName) throws IOException {
        VersionDTO versionDTO = new VersionDTO();
        if (OpenApiConfiguration.GROUP_INFO.containsKey(groupName)) {
            List<String> roles = UtilsService.getUserRoles();

            Set<String> defaultGroupRoles = Set.of(
                AuthoritiesConstants.LEGALREF_ADMIN.toString(),
                AuthoritiesConstants.LEGALREF_CUSTOMER.toString(),
                AuthoritiesConstants.LEGALREF_BUSINESS.toString()
            );

            String groupNameToUse = null;

            if (roles.stream().anyMatch(defaultGroupRoles::contains)) {
                groupNameToUse = OpenApiConfiguration.DEFAULT_GROUP_NAME;
            } else if (roles.contains(AuthoritiesConstants.LEGALREF_SYNCHRONIZER.toString())) {
                groupNameToUse = OpenApiConfiguration.FLUX14_GROUP_NAME;
            }

            if (groupNameToUse != null) {
                Map<String, String> groupInfo = OpenApiConfiguration.GROUP_INFO.get(groupNameToUse);
                versionDTO.setApiVersion(groupInfo.get("version"));
            }
        }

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
