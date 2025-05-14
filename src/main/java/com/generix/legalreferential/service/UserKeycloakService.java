package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.security.RealmConfig;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.custom.UserKeycloak;
import com.generix.legalreferential.service.dto.custom.UserKeycloakCredentials;
import com.generix.legalreferential.service.dto.custom.UserKeycloakDTO;
import com.generix.legalreferential.service.dto.custom.UserKeycloakRoles;
import com.generix.legalreferential.service.mapper.UserKeycloakMapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserKeycloakService {

    private final Logger log = LoggerFactory.getLogger(UserKeycloakService.class);
    private KeycloakRestTemplate oAuth2RestTemplate;

    @Value("${spring.security.oauth2.client.login-user-admin}")
    private String userRoot;

    private String uriAdmin = "/admin/realms/";

    public UserKeycloakService(KeycloakRestTemplate oAuth2RestTemplate) {
        this.oAuth2RestTemplate = oAuth2RestTemplate;
    }

    public UserKeycloakDTO createUser(UserKeycloakDTO userKeycloakDTO) {
        log.debug("Request to save new UserKeycloakDTO : {}", userKeycloakDTO);
        RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
        String uriUsers = realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/users";
        UserKeycloak userToUpdate = UserKeycloakMapper.userKeycloakDtoToUserKeycloak(userKeycloakDTO);
        oAuth2RestTemplate.postForEntity(uriUsers, userToUpdate, UserKeycloak.class);

        UserKeycloakDTO userUpdated =
            this.getAll().stream().filter(el -> el != null && el.getUsername().equals(userKeycloakDTO.getUsername())).findFirst().orElse(null);
        if (Objects.nonNull(userUpdated)) {
            if (userKeycloakDTO.getRoles() != null && !userKeycloakDTO.getRoles().isEmpty()) {
                String urlRoles = uriUsers + "/" + userUpdated.getId() + "/role-mappings/realm";
                oAuth2RestTemplate.postForEntity(urlRoles, userKeycloakDTO.getRoles(), UserKeycloakRoles.class);
            }

            updatePassword(userKeycloakDTO, uriUsers, userUpdated);

            return this.getAll()
                .stream()
                .filter(el -> el != null && el.getUsername().equals(userKeycloakDTO.getUsername()))
                .findFirst()
                .orElse(null);
        } else {
            return null;
        }
    }

    private void updatePassword(UserKeycloakDTO userKeycloakDTO, String uriUsers, UserKeycloakDTO userUpdated) {
        if (userKeycloakDTO.getPassword() != null && userKeycloakDTO.getPassword().length() > 5) {
            UserKeycloakCredentials credentials = new UserKeycloakCredentials();
            credentials.setType("password");
            credentials.setTemporary(false);
            credentials.setValue(userKeycloakDTO.getPassword());

            oAuth2RestTemplate.put(uriUsers + "/" + userUpdated.getId() + "/reset-password", credentials);
        }
    }

    public void deleteUser(String id) {
        log.debug("delete deleteUserKeycloak : {}", id);
        RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
        String uriUsers = realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/users/" + id;
        oAuth2RestTemplate.delete(uriUsers);
    }

    public List<UserKeycloakDTO> getAll() {
        log.debug("find all user in Keycloak repository");
        RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
        String uriListUsers = realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/users";
        List<Map<String, Object>> listUsers = oAuth2RestTemplate.getForObject(uriListUsers, List.class);
        if (listUsers == null) {
            return new ArrayList<>();
        } else {
            return listUsers
                .stream()
                .map(UserKeycloakMapper::objectToUserKeycloak)
                .filter(el -> !el.getUsername().equals(userRoot))
                .map(user -> {
                    String urlRoles = uriListUsers + "/" + user.getId() + "/role-mappings";
                    Map<String, Object> rolesMapping = oAuth2RestTemplate.getForObject(urlRoles, Map.class);
                    List<Map<String, Object>> listRoleMapping = (List) rolesMapping.get("realmMappings");
                    if (listRoleMapping != null) {
                        List<UserKeycloakRoles> listRoles = listRoleMapping
                            .stream()
                            .map(UserKeycloakMapper::objectToUserRolesMapping)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());
                        user.setRoles(listRoles);
                    } else {
                        user.setRoles(Collections.emptyList());
                    }

                    return user;
                })
                .collect(Collectors.toList());
        }
    }

    public UserKeycloakDTO update(UserKeycloakDTO userKeycloakDTO) {
        log.debug("update userKeycloakDTO: {}", userKeycloakDTO);
        RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
        String uriListUsers = realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/users/" + userKeycloakDTO.getId();
        UserKeycloak userToUpdate = UserKeycloakMapper.userKeycloakDtoToUserKeycloak(userKeycloakDTO);
        oAuth2RestTemplate.put(uriListUsers, userToUpdate);

        String urlRoles = uriListUsers + "/role-mappings/realm";
        List<Object> rolesList = oAuth2RestTemplate.getForObject(urlRoles, List.class);
        if (rolesList != null && !rolesList.isEmpty()) {
            List<UserKeycloakRoles> lstRolesToDelete = new ArrayList<>();
            rolesList
                .stream()
                .forEach(el -> {
                    Map<String, String> elMap = (Map) el;
                    UserKeycloakRoles userKeycloakRoles = new UserKeycloakRoles();
                    userKeycloakRoles.setId(elMap.get("id"));
                    userKeycloakRoles.setName(elMap.get("name"));
                    lstRolesToDelete.add(userKeycloakRoles);
                });
            oAuth2RestTemplate.delete(urlRoles, lstRolesToDelete);
        }

        if (userKeycloakDTO.getRoles() != null && !userKeycloakDTO.getRoles().isEmpty()) {
            oAuth2RestTemplate.postForEntity(urlRoles, userKeycloakDTO.getRoles(), UserKeycloakRoles.class);
        }
        updatePassword(userKeycloakDTO, realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/users/", userKeycloakDTO);

        return this.getAll().stream().filter(el -> el != null && el.getId().equals(userKeycloakDTO.getId())).findFirst().orElse(null);
    }

    public Optional<UserKeycloakDTO> getById(String id) {
        RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
        UserKeycloakDTO userKeycloakDTOOptional =
            this.getAll().stream().filter(el -> el != null && el.getId().equals(id)).findFirst().orElse(null);
        if (Objects.nonNull(userKeycloakDTOOptional)) {
            UserKeycloakDTO user = userKeycloakDTOOptional;
            String uriListUsers = realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/users";
            String urlRoles = uriListUsers + "/" + user.getId() + "/role-mappings";
            Map<String, Object> rolesMapping = oAuth2RestTemplate.getForObject(urlRoles, Map.class);
            if (rolesMapping != null) {
                List<Map> listRoleMapping = (List) rolesMapping.get("realmMappings");
                if (listRoleMapping != null) {
                    List<UserKeycloakRoles> listRoles = listRoleMapping
                        .stream()
                        .map(UserKeycloakMapper::objectToUserRolesMapping)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                    user.setRoles(listRoles);
                }
            }
            return Optional.of(user);
        } else {
            return Optional.of(userKeycloakDTOOptional);
        }
    }

    public List<UserKeycloakRoles> getAllKeycloakRoles() {
        log.debug("find all KeycloakRoles in Keycloak repository");
        RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
        String uriListUsers = realmConfig.getUrlbase() + uriAdmin + realmConfig.getRealm() + "/roles";
        List<Map<String, Object>> listRoles = oAuth2RestTemplate.getForObject(uriListUsers, List.class);
        if (listRoles != null && !listRoles.isEmpty()) {
            return listRoles
                .stream()
                .filter(el ->
                    Arrays
                        .asList(
                            AuthoritiesConstants.LEGALREF_ADMIN.name(),
                            AuthoritiesConstants.LEGALREF_BUSINESS.name(),
                            AuthoritiesConstants.LEGALREF_CUSTOMER.name(),
                            AuthoritiesConstants.LEGALREF_SYNCHRONIZER.name()
                        )
                        .contains(el.get("name"))
                )
                .map(UserKeycloakMapper::objectToUserRolesMapping)
                .collect(Collectors.toList());
        } else {
            return new ArrayList<>();
        }
    }
}
