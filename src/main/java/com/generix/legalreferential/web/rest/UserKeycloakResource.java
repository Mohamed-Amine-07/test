package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.security.AuthoritiesConstants;
import com.generix.legalreferential.service.UserKeycloakService;
import com.generix.legalreferential.service.dto.custom.UserKeycloakDTO;
import com.generix.legalreferential.service.dto.custom.UserKeycloakRoles;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing Keycloak users.
 */
@Hidden
@RestController
@RequestMapping("/api/keycloak/admin")
@PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
public class UserKeycloakResource {

    private final Logger log = LoggerFactory.getLogger(UserKeycloakResource.class);

    private static final String ENTITY_NAME = "userKeycloakDTO";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final UserKeycloakService userKeycloakService;

    public UserKeycloakResource(UserKeycloakService userKeycloakService) {
        this.userKeycloakService = userKeycloakService;
    }

    @Hidden
    @GetMapping("/users/{id}")
    public ResponseEntity<UserKeycloakDTO> getUser(@PathVariable String id) {
        log.debug("REST request to get userKeycloakDTO by Id : {}", id);
        Optional<UserKeycloakDTO> userKeycloakDTO = userKeycloakService.getById(id);
        return ResponseUtil.wrapOrNotFound(userKeycloakDTO);
    }

    @Hidden
    @GetMapping("/authorities")
    public ResponseEntity<List<UserKeycloakRoles>> getAllRealmsRoles() {
        log.debug("REST request to get All RealmsRoles");
        List<UserKeycloakRoles> userKeycloakRoles = userKeycloakService.getAllKeycloakRoles();
        return new ResponseEntity<>(userKeycloakRoles, HttpStatus.OK);
    }

    @Hidden
    @GetMapping("/users")
    public ResponseEntity<List<UserKeycloakDTO>> getAllUsers(@ParameterObject Pageable pageable) {
        List<UserKeycloakDTO> listUsers = this.userKeycloakService.getAll();
        return new ResponseEntity<>(listUsers, HttpStatus.OK);
    }

    @Hidden
    @PutMapping("/users/{id}")
    public ResponseEntity<UserKeycloakDTO> updateUserKeycloak(
        @PathVariable(value = "id", required = false) final String id,
        @Valid @RequestBody UserKeycloakDTO userKeycloakDTO
    ) {
        log.debug("REST request to update userKeycloakDTO : {}, {}", id, userKeycloakDTO);
        if (userKeycloakDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, userKeycloakDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        UserKeycloakDTO result = userKeycloakService.update(userKeycloakDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, userKeycloakDTO.getId().toString()))
            .body(result);
    }

    @Hidden
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUserKeycloak(@PathVariable(value = "id", required = false) final String id) {
        log.debug("REST request to delete deleteUserKeycloak : {}", id);

        userKeycloakService.deleteUser(id);

        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    @Hidden
    @PostMapping("/users")
    public ResponseEntity<UserKeycloakDTO> createUserKeycloak(@Valid @RequestBody UserKeycloakDTO userKeycloakDTO)
        throws URISyntaxException {
        log.debug("REST request to save userKeycloak : {}", userKeycloakDTO);

        if (userKeycloakDTO.getId() != null) {
            throw new BadRequestAlertException("A new user cannot already have an id", "userKeycloakDTO", "id");
        } else {
            UserKeycloakDTO newUser = userKeycloakService.createUser(userKeycloakDTO);
            return ResponseEntity
                .created(new URI("/api/admin/users/" + newUser.getUsername()))
                .headers(HeaderUtil.createAlert(applicationName, "userManagement.created", newUser.getUsername()))
                .body(newUser);
        }
    }
}
