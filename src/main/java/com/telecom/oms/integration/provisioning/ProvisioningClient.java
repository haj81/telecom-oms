package com.telecom.oms.integration.provisioning;

import com.telecom.oms.integration.AbstractExternalSystemClient;
import com.telecom.oms.integration.IntegrationRequest;
import com.telecom.oms.integration.IntegrationResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProvisioningClient extends AbstractExternalSystemClient {

    public ProvisioningClient(RestTemplate restTemplate) {
        super(restTemplate);
    }

    @Override
    public String getSystemName() {
        return "PROVISIONING";
    }

    @Override
    public IntegrationResponse call(IntegrationRequest request) {
         log.info("Calling Provisioning: {} {}", request.getMethod(), request.getEndpoint());
         return IntegrationResponse.builder()
                 .success(true)
                 .resultCode("SUCCESS")
                 .data("Dummy Provisioning Response")
                 .build();
    }
}
