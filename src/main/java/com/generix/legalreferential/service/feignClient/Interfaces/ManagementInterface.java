package com.generix.legalreferential.service.feignClient.Interfaces;

import com.generix.legalreferential.service.feignClient.Config.FeignConfiguration;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "Management-Apis", url = "#{@managementUrl}", configuration = FeignConfiguration.class)
public interface ManagementInterface {
    @GetMapping("/health")
    ResponseEntity<?> checkAppHealth();
}
