package com.generix.legalreferential.security.jwt;

import com.generix.legalreferential.domain.PermissionsMatrix;
import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.repository.PermissionsMatrixRepository;
import com.generix.legalreferential.security.SecurityUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.OAuth2TokenIntrospectionClaimNames;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthentication;
import org.springframework.security.oauth2.server.resource.introspection.OAuth2IntrospectionAuthenticatedPrincipal;
import org.springframework.stereotype.Component;
import tech.jhipster.config.JHipsterProperties;

@Component
public class TokenProvider {

    private static final String AUTHORITY_PREFIX = "SCOPE_";
    private static final String AUTHORITIES_KEY = "auth";
    private final JwtParser jwtParser;
    private final long tokenValidityInMilliseconds;
    private final long tokenValidityInMillisecondsForRememberMe;
    private final PermissionsMatrixRepository permissionsMatrixRepository;

    private final List<PermissionsMatrix> listPermissionMatrix;

    public TokenProvider(JHipsterProperties jHipsterProperties, PermissionsMatrixRepository permissionsMatrixRepository) {
        jwtParser = Jwts.parserBuilder().build();
        this.tokenValidityInMilliseconds = 1000 * jHipsterProperties.getSecurity().getAuthentication().getJwt().getTokenValidityInSeconds();
        this.tokenValidityInMillisecondsForRememberMe =
            1000 * jHipsterProperties.getSecurity().getAuthentication().getJwt().getTokenValidityInSecondsForRememberMe();

        this.permissionsMatrixRepository = permissionsMatrixRepository;
        this.listPermissionMatrix = this.permissionsMatrixRepository.findAllPermissions();
    }

    public String createToken(Authentication authentication, boolean rememberMe) {
        String authorities = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(","));

        long now = (new Date()).getTime();
        Date validity;
        if (rememberMe) {
            validity = new Date(now + this.tokenValidityInMillisecondsForRememberMe);
        } else {
            validity = new Date(now + this.tokenValidityInMilliseconds);
        }

        return Jwts
            .builder()
            .setSubject(authentication.getName())
            .claim(AUTHORITIES_KEY, authorities)
            .signWith(null, SignatureAlgorithm.HS512)
            .setExpiration(validity)
            .compact();
    }

    public Authentication getAuthentication(String token) {
        int i = token.lastIndexOf('.');
        String withoutSignature = token.substring(0, i + 1);
        Claims claims = jwtParser.parseClaimsJwt(withoutSignature).getBody();

        List<GrantedAuthority> authorities = SecurityUtils.extractAuthorityFromClaims(claims);

        authorities.addAll(this.addPermissionMatrix(authorities));

        OAuth2AuthenticatedPrincipal auth2AuthenticatedPrincipal = getAuth2AuthenticatedPrincipal(claims);

        Instant iat = auth2AuthenticatedPrincipal.getAttribute(OAuth2TokenIntrospectionClaimNames.IAT);

        Instant exp = auth2AuthenticatedPrincipal.getAttribute(OAuth2TokenIntrospectionClaimNames.EXP);

        OAuth2AccessToken accessToken = new OAuth2AccessToken(OAuth2AccessToken.TokenType.BEARER, token, iat, exp);
        return new BearerTokenAuthentication(auth2AuthenticatedPrincipal, accessToken, authorities);
    }

    private List<SimpleGrantedAuthority> addPermissionMatrix(List<GrantedAuthority> authorities) {
        List<SimpleGrantedAuthority> lstPermissions = new ArrayList<>();
        authorities
            .stream()
            .filter(auth -> auth != null && auth.getAuthority().startsWith("LEGALREF_"))
            .forEach(auth -> {
                try {
                    PermissionsMatrix optMatrix =
                        this.listPermissionMatrix.stream()
                            .filter(el -> el.getRole().equals(AuthoritiesConstants.valueOf(auth.getAuthority())))
                            .findFirst()
                            .orElseThrow(() -> new IllegalStateException("Aucune permission trouvée pour le rôle " + auth.getAuthority()));

                        lstPermissions.add(new SimpleGrantedAuthority("LEGALREF_READ_" + optMatrix.getRead().name()));
                        lstPermissions.add(new SimpleGrantedAuthority("LEGALREF_CREATE_" + optMatrix.getCreate().name()));
                        lstPermissions.add(new SimpleGrantedAuthority("LEGALREF_UPDATE_" + optMatrix.getUpdate().name()));
                        lstPermissions.add(new SimpleGrantedAuthority("LEGALREF_DELETE_" + optMatrix.getDelete().name()));
                        lstPermissions.add(new SimpleGrantedAuthority("LEGALREF_OWNER_" + optMatrix.getOwner().name()));

                } catch (IllegalArgumentException ex) {
                    //ignore exception
                }
            });
        return lstPermissions;
    }

    private OAuth2AuthenticatedPrincipal getAuth2AuthenticatedPrincipal(Claims claims) {
        return convertClaimsSet(claims);
    }

    private OAuth2AuthenticatedPrincipal convertClaimsSet(Map<String, Object> claims) {
        claims.computeIfPresent(
            OAuth2TokenIntrospectionClaimNames.AUD,
            (k, v) -> {
                if (v instanceof String) {
                    return Collections.singletonList(v);
                }
                return v;
            }
        );
        claims.computeIfPresent(OAuth2TokenIntrospectionClaimNames.CLIENT_ID, (k, v) -> v.toString());
        claims.computeIfPresent(OAuth2TokenIntrospectionClaimNames.EXP, (k, v) -> Instant.ofEpochSecond(((Number) v).longValue()));
        claims.computeIfPresent(OAuth2TokenIntrospectionClaimNames.IAT, (k, v) -> Instant.ofEpochSecond(((Number) v).longValue()));
        claims.computeIfPresent(OAuth2TokenIntrospectionClaimNames.ISS, (k, v) -> v.toString());
        claims.computeIfPresent(OAuth2TokenIntrospectionClaimNames.NBF, (k, v) -> Instant.ofEpochSecond(((Number) v).longValue()));
        Collection<GrantedAuthority> authorities = new ArrayList<>();
        claims.computeIfPresent(
            OAuth2TokenIntrospectionClaimNames.SCOPE,
            (k, v) -> {
                if (v instanceof String) {
                    Collection<String> scopes = Arrays.asList(((String) v).split(" "));
                    for (String scope : scopes) {
                        authorities.add(new SimpleGrantedAuthority(AUTHORITY_PREFIX + scope));
                    }
                    return scopes;
                }
                return v;
            }
        );
        return new OAuth2IntrospectionAuthenticatedPrincipal(claims, authorities);
    }

    public boolean validateToken(String authToken) {
        return true;
    }
}
