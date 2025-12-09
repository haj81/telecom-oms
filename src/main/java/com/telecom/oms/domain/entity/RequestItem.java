package com.telecom.oms.domain.entity;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import org.hibernate.annotations.Type;

import java.util.Map;

@Entity
@Table(name = "request_item")
public class RequestItem extends AuditableEntity {

    @Id
    @Column(name = "request_item_id", length = 50)
    private String requestItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", nullable = false)
    private Request request;

    @Column(name = "account_number", length = 50)
    private String accountNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flow_code", nullable = false)
    private Flow flow;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_code", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operation", nullable = false)
    private Operation operation;

    @Column(name = "status", length = 50)
    private String status;

    @Type(JsonType.class)
    @Column(name = "item_payload", columnDefinition = "jsonb")
    private Map<String, Object> itemPayload;

    // Getters and Setters
    public String getRequestItemId() { return requestItemId; }
    public void setRequestItemId(String requestItemId) { this.requestItemId = requestItemId; }

    public Request getRequest() { return request; }
    public void setRequest(Request request) { this.request = request; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public Flow getFlow() { return flow; }
    public void setFlow(Flow flow) { this.flow = flow; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Operation getOperation() { return operation; }
    public void setOperation(Operation operation) { this.operation = operation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Map<String, Object> getItemPayload() { return itemPayload; }
    public void setItemPayload(Map<String, Object> itemPayload) { this.itemPayload = itemPayload; }
}
