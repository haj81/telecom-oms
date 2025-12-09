package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_attribute_value")
public class ProductAttributeValue extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "value_id")
    private Integer valueId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_code", nullable = false)
    private ProductAttribute productAttribute;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_item_id", nullable = false)
    private RequestItem requestItem;
    
    @Column(name = "value", length = 2000)
    private String value;

    public Integer getValueId() { return valueId; }
    public void setValueId(Integer valueId) { this.valueId = valueId; }
    public ProductAttribute getProductAttribute() { return productAttribute; }
    public void setProductAttribute(ProductAttribute productAttribute) { this.productAttribute = productAttribute; }
    public RequestItem getRequestItem() { return requestItem; }
    public void setRequestItem(RequestItem requestItem) { this.requestItem = requestItem; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
