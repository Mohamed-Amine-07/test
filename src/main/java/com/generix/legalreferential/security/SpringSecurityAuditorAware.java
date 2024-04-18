package com.generix.legalreferential.security;

import com.generix.legalreferential.config.Constants;
import java.util.Optional;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

/**
 * Implementation of {@link AuditorAware} based on Spring Security.
 */
@Component
public class SpringSecurityAuditorAware implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        Optional<String> optUser = SecurityUtils.getCurrentUserLogin();
        if (optUser.isPresent()) {
            return Optional.of(SecurityUtils.getIssuerCurrentUser() + "/" + optUser.get());
        } else {
            return Optional.of(Constants.SYSTEM + "/" + Constants.SYSTEM);
        }
    }
}
