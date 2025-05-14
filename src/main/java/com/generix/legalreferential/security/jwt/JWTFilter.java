package com.generix.legalreferential.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Filters incoming requests and installs a Spring Security principal if a valid JWT is found.
 */
public class JWTFilter extends OncePerRequestFilter {

    public static final String AUTHORIZATION_HEADER = "Authorization";

    private final TokenProvider tokenProvider;

    public JWTFilter(TokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    private String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    /**
     * Same contract as for {@code doFilter}, but guaranteed to be just invoked once per request
     * within a single request thread. Provides HttpServletRequest and HttpServletResponse arguments.
     *
     * @param request
     * @param response
     * @param filterChain
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
        // Récupérer le JWT depuis l'en-tête
        String jwt = resolveToken(request);

        // Si le token est présent et valide
        if (StringUtils.hasText(jwt) && this.tokenProvider.validateToken(jwt)) {
            // Créer l'authentification
            Authentication authentication = this.tokenProvider.getAuthentication(jwt);

            // Créer un BearerTokenAuthenticationToken si l'authentification est valide
            if (authentication != null) {
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // Continuer avec le filtre suivant dans la chaîne
        filterChain.doFilter(request, response);
    }
}
