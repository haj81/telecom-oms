package com.telecom.oms.integration.billing;

import com.telecom.oms.integration.AbstractExternalSystemClient;
import com.telecom.oms.integration.IntegrationRequest;
import com.telecom.oms.integration.IntegrationResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BillingClient extends AbstractExternalSystemClient {

    public BillingClient(RestTemplate restTemplate) {
        super(restTemplate);
    }

    @Override
    public String getSystemName() {
        return "BILLING";
    }

    @Override
    public IntegrationResponse call(IntegrationRequest request) {
         log.info("Calling Billing: {} {}", request.getMethod(), request.getEndpoint());
         return IntegrationResponse.builder()
                 .success(true)
                 .resultCode("SUCCESS")
                 .data("Dummy Billing Response")
                 .build();
    }
}
