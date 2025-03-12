package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.enumeration.AppStatus;
import com.generix.legalreferential.service.ManagementService;
import com.generix.legalreferential.service.dto.custom.AppHealthDTO;
import java.util.HashMap;
import java.util.Map;
import org.springframework.boot.actuate.health.HealthComponent;
import org.springframework.boot.actuate.health.HealthEndpoint;
import org.springframework.boot.actuate.health.Status;
import org.springframework.boot.actuate.health.SystemHealth;
import org.springframework.stereotype.Service;

@Service
public class ManagementServiceImpl implements ManagementService {

    private final HealthEndpoint healthEndpoint;

    ManagementServiceImpl(HealthEndpoint healthEndpoint) {
        this.healthEndpoint = healthEndpoint;
    }

    @Override
    public AppHealthDTO healthCheck() {
        HealthComponent healthComponent = this.healthEndpoint.health();
        Map<String, HealthComponent> components = ((SystemHealth) healthComponent).getComponents();

        if (healthComponent.getStatus().equals(Status.UP)) {
            return new AppHealthDTO(AppStatus.UP, "API is running smoothly");
        } else {
            return createComponentFailureResponse(components);
        }
    }

    private AppHealthDTO createComponentFailureResponse(Map<String, HealthComponent> components) {
        Map<String, String> failedComponents = new HashMap<>();

        for (Map.Entry<String, HealthComponent> entry : components.entrySet()) {
            String componentName = entry.getKey();
            HealthComponent componentDetails = entry.getValue();

            Status status = componentDetails.getStatus();

            if (!status.equals(Status.UP)) {
                String description = "db".equals(componentName) ? "Database connection failed" : componentName + " failed";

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
