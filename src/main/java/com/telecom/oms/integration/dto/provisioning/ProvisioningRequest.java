package com.telecom.oms.integration.dto.provisioning;

import java.util.Map;

public class ProvisioningRequest {
    private String requestId;
    private String msisdn;
    private String imsi;
    private String iccid;
    private String serviceProfile; // HIGH_SPEED, VOLTE
    private String status; // ACTIVE, SUSPENDED
    private Map<String, String> networkParameters;

    public ProvisioningRequest() {}
    public ProvisioningRequest(String requestId, String msisdn, String imsi, String iccid, String serviceProfile, String status, Map<String, String> networkParameters) {
        this.requestId = requestId;
        this.msisdn = msisdn;
        this.imsi = imsi;
        this.iccid = iccid;
        this.serviceProfile = serviceProfile;
        this.status = status;
        this.networkParameters = networkParameters;
    }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    public String getMsisdn() { return msisdn; }
    public void setMsisdn(String msisdn) { this.msisdn = msisdn; }
    public String getImsi() { return imsi; }
    public void setImsi(String imsi) { this.imsi = imsi; }
    public String getIccid() { return iccid; }
    public void setIccid(String iccid) { this.iccid = iccid; }
    public String getServiceProfile() { return serviceProfile; }
    public void setServiceProfile(String serviceProfile) { this.serviceProfile = serviceProfile; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Map<String, String> getNetworkParameters() { return networkParameters; }
    public void setNetworkParameters(Map<String, String> networkParameters) { this.networkParameters = networkParameters; }
}
