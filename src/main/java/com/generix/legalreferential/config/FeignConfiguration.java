package com.generix.legalreferential.config;

import com.generix.legalreferential.domain.feignClient.Config.CustomRetryer;
import feign.Logger;
import feign.Retryer;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClientsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import feign.RequestInterceptor;
import feign.RequestTemplate;

@Configuration
@EnableFeignClients(basePackages = "com.generix.legalreferential")
@Import(FeignClientsConfiguration.class)
public class FeignConfiguration {

    /**
     * Set the Feign specific log level to log client REST requests.
     */
    @Bean
    feign.Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    public RequestInterceptor requestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate requestTemplate) {
                // Example: Fetch token from a token service or security context
                String token = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJVcEdtVGR3cDhXanE4QUhTd3U0M0JqQUotek5WS1kzRWZ2WER3VEdkUkxrIn0.eyJleHAiOjE3MzY3ODUyMDQsImlhdCI6MTczNjc4MTYwNCwiYXV0aF90aW1lIjoxNzM2NzgxNjAyLCJqdGkiOiJmZGFmNTcxMC05M2YwLTRlMWItODdmNS0wZjA3OWNmZDMyZmMiLCJpc3MiOiJodHRwczovL2F1dGguc3RhZ2luZy5hcHBzLmdlbmVyaXguYml6L2F1dGgvcmVhbG1zL2xlZ2FscmVmZXJlbnRpYWwyIiwiYXVkIjoiYWNjb3VudCIsInN1YiI6IjViNjgxMGVhLWQ5NTAtNGI2ZC05YTRjLThkMDFlNTFlZjUyMSIsInR5cCI6IkJlYXJlciIsImF6cCI6ImxlZ2FscmVmX2NsaWVudCIsIm5vbmNlIjoiZTkzMWY2NGMtNDVkMi00Y2FlLTg4MzAtNWIwNmU1OWNhZTBjIiwic2Vzc2lvbl9zdGF0ZSI6IjNmMDFmNzc2LTdjODctNDVhYS04M2VmLTBjOTU2MjNhMjViZiIsImFjciI6IjEiLCJhbGxvd2VkLW9yaWdpbnMiOlsiaHR0cDovLzEyNy4wLjAuMTo0MjAwIiwiaHR0cHM6Ly9sZWdhbC1yZWZlcmVudGlhbC1wZXJmLWZyb250LmNoYXNzYWduZS1xYS5nZW5lcml4Z3JvdXAuY29tIiwiaHR0cHM6Ly9sZWdhbHJlZi5xYS5hcHBzLmdlbmVyaXguYml6IiwiaHR0cHM6Ly9sZWdhbHJlZi5kZXYuYXBwcy5nZW5lcml4LmJpeiIsImh0dHBzOi8vbGVnYWwtcmVmZXJlbnRpYWwtZnJvbnQuY2hhc3NhZ25lLXFhLmdlbmVyaXhncm91cC5jb20iLCJodHRwOi8vbGVnYWxyZWYtZnJvbnQuYXBwLXJhbmNoZXItcWEuZ2VuZXJpeGdyb3VwLmNvbSIsImh0dHA6Ly9sb2NhbGhvc3Q6NDIwMCIsImh0dHA6Ly9sZWdhbC1yZWZlcmVudGlhbC1mcm9udC5jaGFzc2FnbmUtcWEuZ2VuZXJpeGdyb3VwLmNvbSIsImh0dHBzOi8vbGVnYWwtcmVmZXJlbnRpYWwtcGVyZi5jaGFzc2FnbmUtcWEuZ2VuZXJpeGdyb3VwLmNvbSIsImh0dHBzOi8vbGVnYWxyZWYudGVzdC5hcHBzLmdlbmVyaXguYml6Il0sInJlc291cmNlX2FjY2VzcyI6eyJhY2NvdW50Ijp7InJvbGVzIjpbIm1hbmFnZS1hY2NvdW50IiwibWFuYWdlLWFjY291bnQtbGlua3MiLCJ2aWV3LXByb2ZpbGUiXX19LCJzY29wZSI6Im9wZW5pZCBlbWFpbCBwcm9maWxlIiwic2lkIjoiM2YwMWY3NzYtN2M4Ny00NWFhLTgzZWYtMGM5NTYyM2EyNWJmIiwiZW1haWxfdmVyaWZpZWQiOnRydWUsInJvbGVzIjpbIm9mZmxpbmVfYWNjZXNzIiwiTEVHQUxSRUZfQURNSU4iLCJ1bWFfYXV0aG9yaXphdGlvbiIsImRlZmF1bHQtcm9sZXMtbGVnYWxyZWZlcmVudGlhbDIiXSwibmFtZSI6ImxlZ2FscmVmIGFkbWluIiwicHJlZmVycmVkX3VzZXJuYW1lIjoibGVnYWxyZWZfYWRtaW4iLCJnaXZlbl9uYW1lIjoibGVnYWxyZWYiLCJmYW1pbHlfbmFtZSI6ImFkbWluIn0.eeCo9XhVUyJsfFIH9OKZR7UnZ_R31jLUise3a1iW766DgUC-pTVSbvOTl84YxR5ZaYSnpRxLGAZSlkU6s6FMaSrZiZ3LEoILQUUbjs2Jh-OsIzabvDxS_8p9TJ3HzEaMGEsCAu7ZsR-299O_OSEJHI-0Ood3mTEVkimsUzMbUnTOPzB69q880sFVwXaCeN4Muok1beDOHGAXSzkb1wOjU2rqdOJHQiEUx_yeqbClQhxjdHeT4vdbZus6i7AeB7NKY4V5oPUYrv_6_kg3SqSaKugpqf-pbUyMb2P6QYV3mkfhaIpEqZqEcQCMF4SVlMFZ6h_A3l127dRjSe2Aq_I9HA"; // Replace with dynamic token fetching logic
                requestTemplate.header("Authorization", "Bearer " + token);
            }
        };
    }
    @Bean
    public Retryer retryer() {
        return new CustomRetryer(3, 1000);
    }
}
