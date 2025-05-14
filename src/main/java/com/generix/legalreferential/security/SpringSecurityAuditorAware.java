package com.generix.legalreferential.security;

import com.generix.legalreferential.shared.Constants;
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
        return SecurityUtils.getCurrentUserLogin()
            .map(user -> SecurityUtils.getIssuerCurrentUser() + "/" + user)
            .or(() -> Optional.of(Constants.SYSTEM + "/" + Constants.SYSTEM));
    }
}
