package com.telecom.oms.integration.dto.provisioning;

import java.util.Map;

public class ProvisioningResponse {
    private String requestId;
    private String status; // SUCCESS, FAILED
    private String activationDate;
    private Map<String, String> activatedFeatures;
    
    public ProvisioningResponse() {}
    
    public ProvisioningResponse(String requestId, String status, String activationDate, Map<String, String> activatedFeatures) {
        this.requestId = requestId;
        this.status = status;
        this.activationDate = activationDate;
        this.activatedFeatures = activatedFeatures;
    }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getActivationDate() { return activationDate; }
    public void setActivationDate(String activationDate) { this.activationDate = activationDate; }
    public Map<String, String> getActivatedFeatures() { return activatedFeatures; }
    public void setActivatedFeatures(Map<String, String> activatedFeatures) { this.activatedFeatures = activatedFeatures; }
}
