package com.generix.legalreferential.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.enumeration.AppStatus;
import com.generix.legalreferential.service.ManagementService;
import com.generix.legalreferential.service.dto.custom.AppHealthDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import com.generix.legalreferential.service.feignClient.Interfaces.ManagementInterface;
import feign.FeignException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.zalando.problem.Status;

@Service
public class ManagementServiceImpl implements ManagementService {

    private final Logger log = LoggerFactory.getLogger(ManagementServiceImpl.class);

    private final ManagementInterface managementInterface;

    private final ObjectMapper objectMapper;

    ManagementServiceImpl(ManagementInterface managementInterface, ObjectMapper objectMapper) {
        this.managementInterface = managementInterface;
        this.objectMapper = objectMapper;
    }

    @Override
    public AppHealthDTO healthCheck() throws Exception {
        try {
            ResponseEntity<?> response = managementInterface.checkAppHealth();
            if (response.getStatusCode().is2xxSuccessful()) {
                Map<String, Object> responseBody = (Map<String, Object>) response.getBody();
                if (responseBody == null || !responseBody.containsKey("status")) {
                    throw new AnnuaireException(
                        Status.BAD_GATEWAY.getReasonPhrase(),
                        Status.BAD_GATEWAY,
                        "Invalid health check response",
                        ErrorConstants.DEFAULT_TYPE
                    );
                }

                AppStatus overallStatus = AppStatus.valueOf(responseBody.get("status").toString());
                Map<String, Object> components = (Map<String, Object>) responseBody.get("components");

                if (overallStatus.equals(AppStatus.UP)) {
                    return new AppHealthDTO(AppStatus.UP, "API is running smoothly");
                } else {
                    return createComponentFailureResponse(components);
                }
            }
            throw new AnnuaireException(
                Status.BAD_GATEWAY.getReasonPhrase(),
                Status.BAD_GATEWAY,
                "Unexpected health check response",
                ErrorConstants.DEFAULT_TYPE
            );
        } catch (FeignException e) {
            log.error("Feign error while calling management healthcheck service: {}", e.getMessage(), e);
            String responseBody = e.contentUTF8();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            Map<String, Object> components = objectMapper.convertValue(jsonNode.get("components"), Map.class);
            return createComponentFailureResponse(components);
        }
    }

    private AppHealthDTO createComponentFailureResponse(Map<String, Object> components) {
        Map<String, String> failedComponents = new HashMap<>();

        for (Map.Entry<String, Object> entry : components.entrySet()) {
            String componentName = entry.getKey();
            Map<String, Object> componentDetails = (Map<String, Object>) entry.getValue();

            String status = componentDetails.get("status").toString();

            if (!status.equals(AppStatus.UP.toString())) {
                String description = "db".equals(componentName)
                    ? "Database connection failed"
                    : Optional
                        .ofNullable((String) componentDetails.get("detail"))
                        .filter(detail -> !detail.isEmpty())
                        .orElse((String) componentDetails.get("description"));

                failedComponents.put(componentName, description != null ? description : componentName + " is down");
            }
        }

        if (failedComponents.isEmpty()) {
            return new AppHealthDTO(AppStatus.DOWN, "Unknown issue detected");
        } else {
            return new AppHealthDTO(AppStatus.DOWN, failedComponents);
        }
    }
}
