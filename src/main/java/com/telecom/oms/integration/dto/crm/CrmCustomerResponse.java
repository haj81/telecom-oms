package com.telecom.oms.integration.dto.crm;

public class CrmCustomerResponse {
    private String customerId;
    private String status; // ACTIVE, INACTIVE
    private String segment; // GOLD, SILVER
    private String creditScore;
    
    public CrmCustomerResponse() {}

    public CrmCustomerResponse(String customerId, String status, String segment, String creditScore) {
        this.customerId = customerId;
        this.status = status;
        this.segment = segment;
        this.creditScore = creditScore;
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getSegment() { return segment; }
    public void setSegment(String segment) { this.segment = segment; }
    public String getCreditScore() { return creditScore; }
    public void setCreditScore(String creditScore) { this.creditScore = creditScore; }
}
