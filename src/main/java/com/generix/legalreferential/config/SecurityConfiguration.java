package com.generix.legalreferential.config;

import static org.springframework.security.config.Customizer.withDefaults;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.security.jwt.*;
import com.generix.tokenvalidator.check.config.TokenValidatorFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.channel.ChannelProcessingFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfiguration {

    private final TokenProvider tokenProvider;
    private final CSPFilter cspFilter;

    @Value("${tokenvalidator.security.url_auth_server}")
    private String urlBaseKeycloak;

    @Value("${tokenvalidator.security.cache_token_delay}")
    private int delayCachetoken;

    @Value("${tokenvalidator.security.cache_certs_keys_delay}")
    private int delayCacheCertsKeys;

    @Value("${application.csp.url_auth_server}")
    private String urlStaging;

    public SecurityConfiguration(TokenProvider tokenProvider, CSPFilter cspFilter) {
        this.tokenProvider = tokenProvider;
        this.cspFilter = cspFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, MvcRequestMatcher.Builder mvc) throws Exception {
        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz ->
                // prettier-ignore
                authz
                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                    .requestMatchers(HttpMethod.GET, "/", "/index.html", "/favicon.ico", "/assets/**").permitAll()
                    .requestMatchers(HttpMethod.GET, "/public/api/**").permitAll()
                    .requestMatchers("/i18n/**").permitAll()
                    .requestMatchers("/swagger-ui/**").permitAll()
                    .requestMatchers("/api/authenticate").permitAll()
                    .requestMatchers("/api/auth-info").permitAll()
                    .requestMatchers("/v3/api-docs/**").permitAll()
                    .requestMatchers("/api/authserv/**").hasAuthority(AuthoritiesConstants.LEGALREF_ADMIN.toString())
                    .requestMatchers("/api/admin/**").hasAuthority(AuthoritiesConstants.LEGALREF_ADMIN.toString())
                    .requestMatchers("/api/**").authenticated()
                    .requestMatchers("/management/health", "/management/health/**", "/management/info", "/management/prometheus").permitAll()
                    .requestMatchers("/management/**").hasAuthority(AuthoritiesConstants.LEGALREF_ADMIN.toString())
                    .requestMatchers("/ppf/**").authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(ex -> ex.authenticationEntryPoint(new JwtAuthenticationEntryPoint()))
            .anonymous(anonymous -> anonymous.disable())
            .addFilterBefore(tokenValidatorFilter(), UsernamePasswordAuthenticationFilter.class)
            .addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class)
            .addFilterAfter(cspFilter(), ChannelProcessingFilter.class)
            .oauth2Client(withDefaults());

        return http.build();
    }

    @Bean
    MvcRequestMatcher.Builder mvc(HandlerMappingIntrospector introspector) {
        return new MvcRequestMatcher.Builder(introspector);
    }

    @Bean
    public TokenValidatorFilter tokenValidatorFilter() {
        return new TokenValidatorFilter(new JwtAuthenticationEntryPoint(), urlBaseKeycloak, delayCachetoken, delayCacheCertsKeys);
    }

    @Bean
    public JWTFilter jwtFilter() {
        return new JWTFilter(tokenProvider);
    }

    @Bean
    public CSPFilter cspFilter() {
        return this.cspFilter;
    }
}
