package com.generix.legalreferential.security;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import java.util.*;
import java.util.stream.*;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.server.resource.authentication.*;

/**
 * Utility class for Spring Security.
 */
public final class SecurityUtils {

    public static final String CLAIMS_NAMESPACE = "https://www.jhipster.tech/";
    public static final String PREFERRED_USERNAME = "preferred_username";

    private SecurityUtils() {}

    /**
     * Get the login of the current user.
     *
     * @return the login of the current user.
     */
    public static Optional<String> getCurrentUserLogin() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        return Optional.ofNullable(extractPrincipal(securityContext.getAuthentication()));
    }

    private static String extractPrincipal(Authentication authentication) {
        if (authentication == null) {
            return null;
        } else if (authentication instanceof BearerTokenAuthentication) {
            Map<String, Object> tokenAttributes = ((BearerTokenAuthentication) authentication).getTokenAttributes();
            if (tokenAttributes.containsKey(PREFERRED_USERNAME)) {
                return (String) tokenAttributes.get(PREFERRED_USERNAME);
            }
        } else if (authentication.getPrincipal() instanceof UserDetails) {
            UserDetails springSecurityUser = (UserDetails) authentication.getPrincipal();
            return springSecurityUser.getUsername();
        } else if (authentication instanceof JwtAuthenticationToken) {
            return (String) ((JwtAuthenticationToken) authentication).getToken().getClaims().get(PREFERRED_USERNAME);
        } else if (authentication.getPrincipal() instanceof DefaultOidcUser) {
            Map<String, Object> attributes = ((DefaultOidcUser) authentication.getPrincipal()).getAttributes();
            if (attributes.containsKey(PREFERRED_USERNAME)) {
                return (String) attributes.get(PREFERRED_USERNAME);
            }
        } else if (authentication.getPrincipal() instanceof String) {
            return (String) authentication.getPrincipal();
        }
        return null;
    }

    /**
     * Check if a user is authenticated.
     *
     * @return true if the user is authenticated, false otherwise.
     */
    public static boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && getAuthorities(authentication).noneMatch(AuthoritiesConstants.ANONYMOUS.name()::equals);
    }

    /**
     * Checks if the current user has any of the authorities.
     *
     * @param authorities the authorities to check.
     * @return true if the current user has any of the authorities, false otherwise.
     */
    public static boolean hasCurrentUserAnyOfAuthorities(String... authorities) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (
            authentication != null && getAuthorities(authentication).anyMatch(authority -> Arrays.asList(authorities).contains(authority))
        );
    }

    /**
     * Checks if the current user has none of the authorities.
     *
     * @param authorities the authorities to check.
     * @return true if the current user has none of the authorities, false otherwise.
     */
    public static boolean hasCurrentUserNoneOfAuthorities(String... authorities) {
        return !hasCurrentUserAnyOfAuthorities(authorities);
    }

    /**
     * Checks if the current user has a specific authority.
     *
     * @param authority the authority to check.
     * @return true if the current user has the authority, false otherwise.
     */
    public static boolean hasCurrentUserThisAuthority(String authority) {
        return hasCurrentUserAnyOfAuthorities(authority);
    }

    private static Stream<String> getAuthorities(Authentication authentication) {
        Collection<? extends GrantedAuthority> authorities = authentication instanceof JwtAuthenticationToken
            ? extractAuthorityFromClaims(((JwtAuthenticationToken) authentication).getToken().getClaims())
            : authentication.getAuthorities();
        return authorities.stream().map(GrantedAuthority::getAuthority);
    }

    public static List<GrantedAuthority> extractAuthorityFromClaims(Map<String, Object> claims) {
        return mapRolesToGrantedAuthorities(getRolesFromClaims(claims));
    }

    @SuppressWarnings("unchecked")
    private static Collection<String> getRolesFromClaims(Map<String, Object> claims) {
        String azpClient = (String) claims.get("azp");
        if (azpClient == null) {
            // No azp client specified, fallback to legacy patterns
            Collection<String> fallbackRoles = (Collection<String>) claims.getOrDefault(
                "groups",
                claims.getOrDefault("roles", claims.getOrDefault(CLAIMS_NAMESPACE + "roles", new ArrayList<>()))
            );
            return fallbackRoles != null ? new LinkedHashSet<>(fallbackRoles) : new ArrayList<>();
        }

        // Accumulate all roles for the specific client from different possible locations
        Set<String> allClientRoles = new LinkedHashSet<>();

        // 1. Check resource_access.{azp_client}.roles (client-specific roles in resource_access)
        Map<String, Object> resourceAccess = (Map<String, Object>) claims.get("resource_access");
        if (resourceAccess != null && resourceAccess.containsKey(azpClient)) {
            Object clientAccess = resourceAccess.get(azpClient);
            if (clientAccess instanceof Map) {
                Map<String, Object> clientAccessMap = (Map<String, Object>) clientAccess;
                if (clientAccessMap.containsKey("roles")) {
                    Collection<String> clientRoles = (Collection<String>) clientAccessMap.get("roles");
                    if (clientRoles != null) {
                        allClientRoles.addAll(clientRoles);
                    }
                }
            }
        }

        // 2. Check realm_access.roles (realm-wide roles that might include client roles)
        Map<String, Object> realmAccess = (Map<String, Object>) claims.get("realm_access");
        if (realmAccess != null && realmAccess.containsKey("roles")) {
            Collection<String> realmRoles = (Collection<String>) realmAccess.get("roles");
            if (realmRoles != null) {
                allClientRoles.addAll(realmRoles);
            }
        }

        // 3. Check top-level roles claim (some realms might put client roles here)
        Collection<String> topLevelRoles = (Collection<String>) claims.get("roles");
        if (topLevelRoles != null) {
            allClientRoles.addAll(topLevelRoles);
        }

        // 4. Check groups claim (alternative location for roles)
        Collection<String> groupRoles = (Collection<String>) claims.get("groups");
        if (groupRoles != null) {
            allClientRoles.addAll(groupRoles);
        }

        // 5. Check namespaced roles (legacy JHipster pattern)
        Collection<String> namespacedRoles = (Collection<String>) claims.get(CLAIMS_NAMESPACE + "roles");
        if (namespacedRoles != null) {
            allClientRoles.addAll(namespacedRoles);
        }

        return allClientRoles;
    }

    private static List<GrantedAuthority> mapRolesToGrantedAuthorities(Collection<String> roles) {
        return roles.stream().filter(role -> role.startsWith("LEGALREF_")).map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }

    public static String getIssuerCurrentUser() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        } else {
            Map<String, Object> tokenAttributes = authentication instanceof JwtAuthenticationToken
                ? ((JwtAuthenticationToken) authentication).getTokenAttributes()
                : authentication instanceof BearerTokenAuthentication
                    ? ((BearerTokenAuthentication) authentication).getTokenAttributes()
                    : new HashMap<>();
            return (String) tokenAttributes.get("iss");
        }
    }

    public static String getClientIDCurrentUser() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        } else {
            Map<String, Object> tokenAttributes = authentication instanceof JwtAuthenticationToken
                ? ((JwtAuthenticationToken) authentication).getTokenAttributes()
                : authentication instanceof BearerTokenAuthentication
                    ? ((BearerTokenAuthentication) authentication).getTokenAttributes()
                    : new HashMap<>();
            return (String) tokenAttributes.get("azp");
        }
    }

    public static String getPreferredUsernameCurrentUser() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        } else {
            Map<String, Object> tokenAttributes = authentication instanceof JwtAuthenticationToken
                ? ((JwtAuthenticationToken) authentication).getTokenAttributes()
                : authentication instanceof BearerTokenAuthentication
                    ? ((BearerTokenAuthentication) authentication).getTokenAttributes()
                    : new HashMap<>();
            return (String) tokenAttributes.get("preferred_username");
        }
    }

    public static RealmConfig getRealmFromConnectedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> mapClaims = ((BearerTokenAuthentication) authentication).getTokenAttributes();
        String clientId = (String) mapClaims.get("azp");
        String fullUrl = (String) mapClaims.get("iss");
        String realm = fullUrl.substring(fullUrl.indexOf("realms/") + 7);
        String urlBase = fullUrl.substring(0, fullUrl.indexOf("/realms/"));
        return new RealmConfig(realm, fullUrl, urlBase, clientId);
    }
}
