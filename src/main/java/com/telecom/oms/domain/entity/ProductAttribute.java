package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_attribute")
public class ProductAttribute extends AuditableEntity {

    @Id
    @Column(name = "product_attribute_code", length = 50)
    private String attributeCode;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_code", nullable = false)
    private Product product;
    
    @Column(name = "product_attribute_name", nullable = false, length = 200)
    private String attributeName;
    
    @Column(name = "default_value", length = 2000)
    private String defaultValue;
    
    @Column(name = "is_mandatory")
    private Boolean isMandatory = false;

    public String getAttributeCode() { return attributeCode; }
    public void setAttributeCode(String attributeCode) { this.attributeCode = attributeCode; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public String getAttributeName() { return attributeName; }
    public void setAttributeName(String attributeName) { this.attributeName = attributeName; }
    public String getDefaultValue() { return defaultValue; }
    public void setDefaultValue(String defaultValue) { this.defaultValue = defaultValue; }
    public Boolean getIsMandatory() { return isMandatory; }
    public void setIsMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; }
}
