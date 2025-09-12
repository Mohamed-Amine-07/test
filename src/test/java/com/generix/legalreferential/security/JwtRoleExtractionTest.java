package com.generix.legalreferential.security;

import static org.assertj.core.api.Assertions.assertThat;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

/**
 * Test class to verify JWT role extraction works correctly for both new and old realm configurations.
 * This test demonstrates the fix for the bug where LegalRef roles should be in realm_access.roles
 * instead of resource_access.legalref_client.roles.
 */
class JwtRoleExtractionTest {

    @Test
    void testNewRealmConfiguration_RealmAccessRoles() {
        // Test the expected new token format from the bug report
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "https://auth.apps.generix.biz/auth/realms/pytheaspreprod");
        claims.put("aud", "account");
        claims.put("azp", "test-julien");
        claims.put("typ", "Bearer");
        
        // New realm configuration: roles in realm_access.roles
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList(
            "offline_access",
            "LEGALREF_BUSINESS",
            "uma_authorization",
            "default-roles-pytheaspreprod",
            "LEGALREF_CUSTOMER"
        ));
        claims.put("realm_access", realmAccess);
        
        Map<String, Object> resourceAccess = new HashMap<>();
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("manage-account", "manage-account-links", "view-profile"));
        resourceAccess.put("account", account);
        claims.put("resource_access", resourceAccess);
        
        claims.put("scope", "email profile");
        claims.put("clientId", "test-julien");
        claims.put("preferred_username", "service-account-test-julien");
        claims.put("email_verified", false);

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_BUSINESS"),
            new SimpleGrantedAuthority("LEGALREF_CUSTOMER")
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        assertThat(authorities).isNotNull().isNotEmpty().hasSize(2).containsAll(expectedAuthorities);
    }

    @Test
    void testOldRealmConfiguration_ResourceAccessRoles() {
        // Test the current token format from the bug report
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "https://auth-test.staging.apps.generix.biz/auth/realms/legalreferential");
        claims.put("aud", Arrays.asList("legalref_client", "account"));
        claims.put("azp", "legalref_synchronizer");
        
        // Old realm configuration: roles in resource_access.legalref_client.roles
        Map<String, Object> resourceAccess = new HashMap<>();
        Map<String, Object> legalrefClient = new HashMap<>();
        legalrefClient.put("roles", Arrays.asList("LEGALREF_ADMIN"));
        resourceAccess.put("legalref_client", legalrefClient);
        
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("manage-account", "manage-account-links", "view-profile"));
        resourceAccess.put("account", account);
        claims.put("resource_access", resourceAccess);
        
        // Top-level roles (should be ignored when resource_access has LEGALREF roles)
        claims.put("roles", Arrays.asList(
            "LEGALREF_SYNCHRONIZER",
            "default-roles-legalreferential",
            "offline_access",
            "LEGALREF_ADMIN",
            "uma_authorization"
        ));
        
        claims.put("preferred_username", "legalref_admin");
        claims.put("email_verified", true);

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_SYNCHRONIZER"), // from top-level roles
            new SimpleGrantedAuthority("LEGALREF_ADMIN")         // from top-level roles
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should accumulate LEGALREF roles from all locations for azp client (legalref_synchronizer)
        // The resource_access.legalref_client.roles is ignored because it doesn't match azp
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(2).containsAll(expectedAuthorities);
    }

    @Test
    void testFallbackToTopLevelRoles() {
        // Test fallback when neither realm_access nor resource_access contain LEGALREF roles
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "https://auth.example.com/auth/realms/test");
        
        // No realm_access or resource_access with LEGALREF roles
        claims.put("roles", Arrays.asList(
            "LEGALREF_BUSINESS",
            "default-roles-test",
            "offline_access"
        ));

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_BUSINESS")
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        assertThat(authorities).isNotNull().isNotEmpty().hasSize(1).containsAll(expectedAuthorities);
    }

    @Test
    void testBackwardCompatibilityPriority() {
        // Test fallback behavior when no azp is specified
        Map<String, Object> claims = new HashMap<>();

        // No azp specified, should fallback to legacy patterns
        claims.put("roles", Arrays.asList("LEGALREF_CUSTOMER")); // Should be used (fallback)

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_CUSTOMER")
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should fallback to legacy patterns when no azp is specified
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(1).containsAll(expectedAuthorities);
    }

    @Test
    void testRealUserTokenFromIssue() {
        // Test the actual token from the user's issue
        Map<String, Object> claims = new HashMap<>();
        claims.put("azp", "legalref_client");

        // realm_access.roles contains LEGALREF_ADMIN
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList(
            "default-roles-legalreferential4",
            "offline_access",
            "LEGALREF_ADMIN",
            "uma_authorization"
        ));
        claims.put("realm_access", realmAccess);

        // resource_access only has account, NOT legalref_client
        Map<String, Object> resourceAccess = new HashMap<>();
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("manage-account", "manage-account-links", "view-profile"));
        resourceAccess.put("account", account);
        claims.put("resource_access", resourceAccess);

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_ADMIN") // Should be extracted from realm_access.roles
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should extract LEGALREF_ADMIN from realm_access.roles even when resource_access.legalref_client doesn't exist
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(1).containsAll(expectedAuthorities);
    }

    @Test
    void testUserProvidedTokenExample() {
        // Test with the exact token structure provided by the user
        // Should accumulate ALL roles from different locations for the azp client
        Map<String, Object> claims = new HashMap<>();
        claims.put("exp", 1757724204);
        claims.put("iat", 1757688204);
        claims.put("jti", "6d019a75-1d7f-4b4d-941e-ae50c8e38596");
        claims.put("iss", "https://auth.staging.apps.generix.biz/auth/realms/legalreferential4");
        claims.put("aud", "account");
        claims.put("sub", "ef03e7f8-f356-43b7-a2d7-be803da47b69");
        claims.put("typ", "Bearer");
        claims.put("azp", "legalref_synchronizer"); // This determines which client we're extracting for
        claims.put("acr", "1");

        // realm_access with roles (should be included - accumulated)
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList(
            "default-roles-legalreferential4",
            "LEGALREF_SYNCHRONIZER",
            "offline_access",
            "uma_authorization"
        ));
        claims.put("realm_access", realmAccess);

        // resource_access with client-specific roles (should be included - accumulated)
        Map<String, Object> resourceAccess = new HashMap<>();
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("manage-account")); // Different client, should be ignored
        resourceAccess.put("account", account);

        Map<String, Object> legalrefSynchronizer = new HashMap<>();
        legalrefSynchronizer.put("roles", Arrays.asList("LEGALREF_ADMIN")); // Should be included (matches azp)
        resourceAccess.put("legalref_synchronizer", legalrefSynchronizer);
        claims.put("resource_access", resourceAccess);

        // Top-level roles (should be included - accumulated)
        claims.put("roles", Arrays.asList("LEGALREF_BUSINESS"));

        claims.put("scope", "email profile");
        claims.put("email_verified", false);
        claims.put("clientId", "legalref_synchronizer");
        claims.put("clientHost", "176.168.211.115");
        claims.put("preferred_username", "service-account-legalref_synchronizer");
        claims.put("clientAddress", "176.168.211.115");

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_ADMIN"),        // from resource_access.legalref_synchronizer.roles
            new SimpleGrantedAuthority("LEGALREF_SYNCHRONIZER"), // from realm_access.roles
            new SimpleGrantedAuthority("LEGALREF_BUSINESS")      // from top-level roles
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should accumulate ALL LEGALREF roles from different locations for the azp client
        // (non-LEGALREF roles are filtered out by mapRolesToGrantedAuthorities)
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(3).containsAll(expectedAuthorities);
    }

    @Test
    void testClientSpecificRolesAccumulation() {
        // Test that roles are accumulated from all locations for the azp client, ignoring other clients
        Map<String, Object> claims = new HashMap<>();
        claims.put("azp", "legalref_client");

        // realm_access with roles (should be included - accumulated)
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList("LEGALREF_ADMIN"));
        claims.put("realm_access", realmAccess);

        // resource_access with multiple clients
        Map<String, Object> resourceAccess = new HashMap<>();

        // Other client roles (should be ignored)
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("LEGALREF_SYNCHRONIZER"));
        resourceAccess.put("account", account);

        // Client-specific roles matching azp (should be included - accumulated)
        Map<String, Object> legalrefClient = new HashMap<>();
        legalrefClient.put("roles", Arrays.asList("LEGALREF_BUSINESS"));
        resourceAccess.put("legalref_client", legalrefClient);

        claims.put("resource_access", resourceAccess);

        // Top-level roles (should be included - accumulated)
        claims.put("roles", Arrays.asList("LEGALREF_CUSTOMER"));

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_BUSINESS"),  // from resource_access.legalref_client.roles
            new SimpleGrantedAuthority("LEGALREF_ADMIN"),     // from realm_access.roles
            new SimpleGrantedAuthority("LEGALREF_CUSTOMER")   // from top-level roles
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should accumulate roles from all locations for the azp client, ignoring other clients
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(3).containsAll(expectedAuthorities);

        // Verify it doesn't contain roles from other clients
        assertThat(authorities).doesNotContain(
            new SimpleGrantedAuthority("LEGALREF_SYNCHRONIZER")
        );
    }

    @Test
    void testAccumulationWhenNoClientSpecificResourceAccess() {
        // Test accumulation from all locations when no resource_access for azp client exists
        Map<String, Object> claims = new HashMap<>();
        claims.put("azp", "nonexistent_client");

        // realm_access with roles (should be included)
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList("LEGALREF_CUSTOMER"));
        claims.put("realm_access", realmAccess);

        // Top-level roles (should be included)
        claims.put("roles", Arrays.asList("LEGALREF_ADMIN"));

        // Groups (should be included)
        claims.put("groups", Arrays.asList("LEGALREF_BUSINESS"));

        // resource_access without the azp client (should be ignored)
        Map<String, Object> resourceAccess = new HashMap<>();
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("manage-account"));
        resourceAccess.put("account", account);
        claims.put("resource_access", resourceAccess);

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_CUSTOMER"),  // from realm_access.roles
            new SimpleGrantedAuthority("LEGALREF_ADMIN"),     // from top-level roles
            new SimpleGrantedAuthority("LEGALREF_BUSINESS")   // from groups
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should accumulate from all locations when no client-specific resource_access exists
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(3).containsAll(expectedAuthorities);

        // Should not include roles from other clients
        assertThat(authorities).doesNotContain(
            new SimpleGrantedAuthority("manage-account")
        );
    }

    @Test
    void testMultipleRolesFromClientAccumulation() {
        // Test that multiple roles from the client are accumulated into a set
        Map<String, Object> claims = new HashMap<>();
        claims.put("azp", "legalref_client");

        // resource_access with multiple roles for the client
        Map<String, Object> resourceAccess = new HashMap<>();
        Map<String, Object> legalrefClient = new HashMap<>();
        legalrefClient.put("roles", Arrays.asList(
            "LEGALREF_BUSINESS",
            "LEGALREF_ADMIN",
            "LEGALREF_CUSTOMER",
            "LEGALREF_BUSINESS" // Duplicate to test deduplication
        ));
        resourceAccess.put("legalref_client", legalrefClient);
        claims.put("resource_access", resourceAccess);

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_BUSINESS"),
            new SimpleGrantedAuthority("LEGALREF_ADMIN"),
            new SimpleGrantedAuthority("LEGALREF_CUSTOMER")
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should accumulate all unique roles from the client (3 unique roles, not 4)
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(3).containsAll(expectedAuthorities);
    }

    @Test
    void testAccumulationIgnoresOtherClients() {
        // Test that roles are accumulated from all locations for azp client, ignoring other clients
        Map<String, Object> claims = new HashMap<>();
        claims.put("azp", "legalref_synchronizer");

        // realm_access with roles (should be included)
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList("LEGALREF_ADMIN", "default-roles"));
        claims.put("realm_access", realmAccess);

        // resource_access with multiple clients
        Map<String, Object> resourceAccess = new HashMap<>();

        // Other client roles (should be ignored)
        Map<String, Object> account = new HashMap<>();
        account.put("roles", Arrays.asList("LEGALREF_BUSINESS"));
        resourceAccess.put("account", account);

        Map<String, Object> legalrefClient = new HashMap<>();
        legalrefClient.put("roles", Arrays.asList("LEGALREF_CUSTOMER"));
        resourceAccess.put("legalref_client", legalrefClient);

        // Target client roles (should be included)
        Map<String, Object> legalrefSynchronizer = new HashMap<>();
        legalrefSynchronizer.put("roles", Arrays.asList("LEGALREF_SYNCHRONIZER"));
        resourceAccess.put("legalref_synchronizer", legalrefSynchronizer);

        claims.put("resource_access", resourceAccess);

        // Top-level roles (should be included)
        claims.put("roles", Arrays.asList("LEGALREF_OPERATOR"));

        List<GrantedAuthority> expectedAuthorities = Arrays.asList(
            new SimpleGrantedAuthority("LEGALREF_SYNCHRONIZER"), // from resource_access.legalref_synchronizer.roles
            new SimpleGrantedAuthority("LEGALREF_ADMIN"),        // from realm_access.roles
            new SimpleGrantedAuthority("LEGALREF_OPERATOR")      // from top-level roles
        );

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        // Should accumulate LEGALREF roles from all locations for azp client, ignoring other clients
        // (non-LEGALREF roles like "default-roles" are filtered out by mapRolesToGrantedAuthorities)
        assertThat(authorities).isNotNull().isNotEmpty().hasSize(3).containsAll(expectedAuthorities);

        // Verify it doesn't contain roles from other clients
        assertThat(authorities).doesNotContain(
            new SimpleGrantedAuthority("LEGALREF_BUSINESS"),
            new SimpleGrantedAuthority("LEGALREF_CUSTOMER")
        );
    }
}
