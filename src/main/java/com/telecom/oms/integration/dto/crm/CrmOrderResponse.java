package com.telecom.oms.integration.dto.crm;

public class CrmOrderResponse {
    private String crmOrderId;
    private String externalOrderId;
    private String status; // COMPLETED, FAILED
    private String message;
    
    public CrmOrderResponse() {}
    
    public CrmOrderResponse(String crmOrderId, String externalOrderId, String status, String message) {
        this.crmOrderId = crmOrderId;
        this.externalOrderId = externalOrderId;
        this.status = status;
        this.message = message;
    }

    public String getCrmOrderId() { return crmOrderId; }
    public void setCrmOrderId(String crmOrderId) { this.crmOrderId = crmOrderId; }
    public String getExternalOrderId() { return externalOrderId; }
    public void setExternalOrderId(String externalOrderId) { this.externalOrderId = externalOrderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
