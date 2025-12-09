package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "process_attribute_value")
public class ProcessAttributeValue extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "value_id")
    private Integer valueId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_code", nullable = false)
    private ProcessAttribute processAttribute;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", nullable = false)
    private Request request;
    
    @Column(name = "value", length = 2000)
    private String value;

    public Integer getValueId() { return valueId; }
    public void setValueId(Integer valueId) { this.valueId = valueId; }
    public ProcessAttribute getProcessAttribute() { return processAttribute; }
    public void setProcessAttribute(ProcessAttribute processAttribute) { this.processAttribute = processAttribute; }
    public Request getRequest() { return request; }
    public void setRequest(Request request) { this.request = request; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
