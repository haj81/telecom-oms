package com.telecom.oms.integration.dto.crm;

import java.util.List;

/**
 * Represents a CRM Order Request.
 */
public class CrmOrderRequest {
    private String externalOrderId; // OMS Request ID
    private String customerId;
    private String orderType; // NEW, MODIFY, CANCEL
    private String channel;
    private List<CrmOrderItem> items;
    private String correlationId; // Unique identifier for tracking the request

    public CrmOrderRequest() {}
    
    public CrmOrderRequest(String externalOrderId, String customerId, String orderType, String channel, List<CrmOrderItem> items, String correlationId) {
        this.externalOrderId = externalOrderId;
        this.customerId = customerId;
        this.orderType = orderType;
        this.channel = channel;
        this.items = items;
        this.correlationId = correlationId;
    }

    public String getExternalOrderId() { return externalOrderId; }
    public void setExternalOrderId(String externalOrderId) { this.externalOrderId = externalOrderId; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public List<CrmOrderItem> getItems() { return items; }
    public void setItems(List<CrmOrderItem> items) { this.items = items; }
    
    /**
     * Gets the correlation ID for the order request.
     * 
     * @return the correlation ID
     */
    public String getCorrelationId() { return correlationId; }
    
    /**
     * Sets the correlation ID for the order request.
     * 
     * @param correlationId the correlation ID to set
     */
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }

    /**
     * Gets the correlation ID for the order request.
     * 
     * @return the correlation ID
     */
    public String getCorrelationId() { return correlationId; }
    
    /**
     * Sets the correlation ID for the order request.
     * 
     * @param correlationId the correlation ID to set
     */
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }

    public static class CrmOrderItem {
        private String productCode;
        private String action; // ADD, DELETE
        private int quantity;
        
        public CrmOrderItem() {}
        public CrmOrderItem(String productCode, String action, int quantity) {
            this.productCode = productCode;
            this.action = action;
            this.quantity = quantity;
        }
        
        public String getProductCode() { return productCode; }
        public void setProductCode(String productCode) { this.productCode = productCode; }
        public String getAction() { return action; }
        public void setAction(String action) { this.action = action; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}