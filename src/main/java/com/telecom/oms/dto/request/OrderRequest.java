package com.telecom.oms.dto.request;

import jakarta.validation.constraints.NotNull;
import java.util.Map;

public class OrderRequest {
    @NotNull(message = "Party ID is required")
    private String partyId;
    
    @NotNull(message = "Product Code is required")
    private String productCode;
    
    @NotNull(message = "Operation is required")
    private String operation;
    
    @NotNull(message = "Channel is required")
    private String channel;
    
    private Map<String, Object> payload;

    public String getPartyId() { return partyId; }
    public void setPartyId(String partyId) { this.partyId = partyId; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public Map<String, Object> getPayload() { return payload; }
    public void setPayload(Map<String, Object> payload) { this.payload = payload; }
}
