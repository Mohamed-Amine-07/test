package com.generix.legalreferential.config;

import com.generix.legalreferential.domain.enumeration.AuthoritiesConstants;
import com.generix.legalreferential.security.jwt.JWTConfigurer;
import com.generix.legalreferential.security.jwt.TokenProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.channel.ChannelProcessingFilter;
import org.zalando.problem.spring.web.advice.security.SecurityProblemSupport;
import tech.jhipster.config.JHipsterProperties;

@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true)
@Import(SecurityProblemSupport.class)
public class SecurityConfiguration {

    private final JHipsterProperties jHipsterProperties;

    private final SecurityProblemSupport problemSupport;

    private final TokenProvider tokenProvider;

    @Value("${tokenvalidator.security.url_auth_server}")
    private String urlBaseKeycloak;

    @Value("${tokenvalidator.security.cache_token_delay}")
    private int delayCachetoken;

    @Value("${tokenvalidator.security.cache_certs_keys_delay}")
    private int delayCacheCertsKeys;

    @Value("${application.csp.url_auth_server}")
    private String urlStaging;

    private final ApplicationProperties applicationProperties;

    public SecurityConfiguration(
        JHipsterProperties jHipsterProperties,
        SecurityProblemSupport problemSupport,
        TokenProvider tokenProvider,
        ApplicationProperties applicationProperties
    ) {
        this.problemSupport = problemSupport;
        this.jHipsterProperties = jHipsterProperties;
        this.tokenProvider = tokenProvider;
        this.applicationProperties = applicationProperties;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // @formatter:off
        http
            .csrf()
            .disable()
            .exceptionHandling()
                .authenticationEntryPoint(this.problemSupport)
                .accessDeniedHandler(this.problemSupport)
        .and()
            .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        .and()
            .authorizeRequests()
            .antMatchers(HttpMethod.OPTIONS, "/**").permitAll()
            .antMatchers("/app/**/*.{js,html}").permitAll()
            .antMatchers("/i18n/**").permitAll()
            .antMatchers("/swagger-ui/**").permitAll()
            .antMatchers("/api/authenticate").permitAll()
            .antMatchers("/api/auth-info").permitAll()
            .antMatchers("/api/authserv/**").hasAuthority(AuthoritiesConstants.LEGALREF_ADMIN.toString())
            .antMatchers("/api/admin/**").hasAuthority(AuthoritiesConstants.LEGALREF_ADMIN.toString())
            .antMatchers("/api/**").authenticated()
            .antMatchers("/management/health").permitAll()
            .antMatchers("/management/health/**").permitAll()
            .antMatchers("/management/info").permitAll()
            .antMatchers("/management/prometheus").permitAll()
            .antMatchers("/management/**").hasAuthority(AuthoritiesConstants.LEGALREF_ADMIN.toString())
            .antMatchers("/v1/**").hasAuthority(AuthoritiesConstants.LEGALREF_SYNCHRONIZER.toString())
            .antMatchers("/lignes-annuaire-et-codes-routage/**").authenticated()
        .and()
            .httpBasic()
        .and()
            .apply(securityConfigurerAdapter());
        http.addFilterAfter(new CSPFilter(http, this.applicationProperties), ChannelProcessingFilter.class);

        return http.build();
        // @formatter:on
    }

    private JWTConfigurer securityConfigurerAdapter() {
        return new JWTConfigurer(this.tokenProvider, this.urlBaseKeycloak, this.delayCachetoken, this.delayCacheCertsKeys);
    }
}
