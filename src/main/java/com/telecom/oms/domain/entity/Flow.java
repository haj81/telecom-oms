package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "flow")
public class Flow extends AuditableEntity {

    @Id
    @Column(name = "flow_code", length = 50)
    private String flowCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_code", nullable = false)
    private Product product;

    @Column(name = "process_code", nullable = false, length = 50)
    private String processCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operation", nullable = false)
    private Operation operation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "channel", nullable = false)
    private Channel channel;

    @Column(name = "is_active")
    private Boolean isActive = true;

    // Getters and Setters
    public String getFlowCode() { return flowCode; }
    public void setFlowCode(String flowCode) { this.flowCode = flowCode; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public String getProcessCode() { return processCode; }
    public void setProcessCode(String processCode) { this.processCode = processCode; }

    public Operation getOperation() { return operation; }
    public void setOperation(Operation operation) { this.operation = operation; }

    public Channel getChannel() { return channel; }
    public void setChannel(Channel channel) { this.channel = channel; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
