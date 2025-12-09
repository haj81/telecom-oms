package com.telecom.oms.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaAuditing
public class DatabaseConfig {
    // Basic JPA setup is handled by Spring Boot starter.
    // This class is ensuring transaction management and auditing are enabled.
}
