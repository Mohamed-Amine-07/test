package com.generix.legalreferential.config;

import com.generix.legalreferential.security.RealmConfig;
import com.generix.legalreferential.security.SecurityUtils;
import javax.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManagerResolver;
import org.springframework.security.oauth2.server.resource.introspection.NimbusOpaqueTokenIntrospector;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector;

@Configuration
public class CustomAuthenticationManagerResolver implements AuthenticationManagerResolver<HttpServletRequest> {

    @Override
    public AuthenticationManager resolve(HttpServletRequest request) {
        String tenantid = request.getHeader("tenant");
        OpaqueTokenIntrospector opaquetokenintrospector;
        if (tenantid == null) {
            throw new RuntimeException("tenant is not set in header");
        }
        RealmConfig realmConfig = SecurityUtils.getRealmsCache(tenantid);
        if (realmConfig == null) {
            throw new RuntimeException("Config Realm not Found");
        } else {
            opaquetokenintrospector =
                new NimbusOpaqueTokenIntrospector(
                    realmConfig.getUrl() + "/protocol/openid-connect/token/introspect",
                    realmConfig.getClientid(),
                    realmConfig.getClientsecret()
                );
        }
        return new CustomOpaqueTokenAuthenticationProvider(opaquetokenintrospector)::authenticate;
    }
}
