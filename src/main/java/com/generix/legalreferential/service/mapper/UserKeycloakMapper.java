package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.service.dto.custom.UserKeycloak;
import com.generix.legalreferential.service.dto.custom.UserKeycloakDTO;
import com.generix.legalreferential.service.dto.custom.UserKeycloakRoles;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class UserKeycloakMapper {

    public static UserKeycloakDTO objectToUserKeycloak(Map obj) {
        if (obj == null) {
            return null;
        } else {
            UserKeycloakDTO user = new UserKeycloakDTO();
            user.setId((String) obj.get("id"));
            user.setUsername((String) obj.get("username"));
            user.setFirstName((String) obj.get("firstName"));
            user.setLastName((String) obj.get("lastName"));
            user.setEmail((String) obj.get("email"));
            user.setEnabled((boolean) obj.get("enabled"));
            return user;
        }
    }

    public static UserKeycloakRoles objectToUserRolesMapping(Map obj) {
        if (obj == null) {
            return null;
        } else {
            String role = ((String) obj.get("name"));
            if (
                AuthoritiesConstants.LEGALREF_ADMIN.name().equals(role) ||
                AuthoritiesConstants.LEGALREF_BUSINESS.name().equals(role) ||
                AuthoritiesConstants.LEGALREF_CUSTOMER.name().equals(role) ||
                AuthoritiesConstants.LEGALREF_SYNCHRONIZER.name().equals(role) ||
                AuthoritiesConstants.ANONYMOUS.name().equals(role)
            ) {
                UserKeycloakRoles userRole = new UserKeycloakRoles();
                userRole.setId((String) obj.get("id"));
                userRole.setName(role);
                return userRole;
            } else {
                return null;
            }
        }
    }

    public static UserKeycloak userKeycloakDtoToUserKeycloak(UserKeycloakDTO obj) {
        if (obj == null) {
            return null;
        } else {
            UserKeycloak user = new UserKeycloak();
            user.setId(obj.getId());
            user.setFirstName(obj.getFirstName());
            user.setLastName(obj.getLastName());
            user.setEmail(obj.getEmail());
            user.setEnabled(obj.isEnabled());
            user.setUsername(obj.getUsername());
            return user;
        }
    }
}
