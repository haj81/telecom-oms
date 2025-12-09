package com.telecom.oms.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.RestTemplate;

public abstract class AbstractExternalSystemClient implements ExternalSystemClient {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final RestTemplate restTemplate;

    protected AbstractExternalSystemClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Common logic for logging or error handling could go here
    protected IntegrationResponse handleError(Exception e) {
        log.error("Integration error: ", e);
        return IntegrationResponse.builder()
                .success(false)
                .resultCode("ERROR")
                .errorMessage(e.getMessage())
                .build();
    }
}
