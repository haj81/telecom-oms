package com.telecom.oms.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "process_attribute")
public class ProcessAttribute extends AuditableEntity {

    @Id
    @Column(name = "process_attribute_code", length = 50)
    private String attributeCode;
    
    @Column(name = "process_attribute_name", nullable = false, length = 200)
    private String attributeName;

    public String getAttributeCode() { return attributeCode; }
    public void setAttributeCode(String attributeCode) { this.attributeCode = attributeCode; }
    public String getAttributeName() { return attributeName; }
    public void setAttributeName(String attributeName) { this.attributeName = attributeName; }
}
