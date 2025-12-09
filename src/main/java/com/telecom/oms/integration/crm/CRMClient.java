package com.telecom.oms.integration.crm;

import com.telecom.oms.integration.AbstractExternalSystemClient;
import com.telecom.oms.integration.IntegrationRequest;
import com.telecom.oms.integration.IntegrationResponse;
import com.telecom.oms.integration.ExternalSystemClient; // Ensure interface is implemented
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CRMClient extends AbstractExternalSystemClient {

    public CRMClient(RestTemplate restTemplate) {
        super(restTemplate);
    }

    @Override
    public String getSystemName() {
        return "CRM";
    }

    public IntegrationResponse call(IntegrationRequest request) {
         log.info("Calling CRM: {} {}", request.getMethod(), request.getEndpoint());
         return IntegrationResponse.builder()
                 .success(true)
                 .resultCode("SUCCESS")
                 .data("Dummy CRM Response")
                 .build();
    }
    
    // Check if ExternalSystemClient has other methods like 'call(String,String...)'
    // Based on AbstractExternalSystemClient, it likely implements ExternalSystemClient.
    // Ensure we override what's needed.
}
