package com.generix.legalreferential.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.*;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories({ "com.generix.legalreferential.repository" })
@EnableJpaAuditing(auditorAwareRef = "springSecurityAuditorAware")
@EnableTransactionManagement
public class DatabaseConfiguration {}
