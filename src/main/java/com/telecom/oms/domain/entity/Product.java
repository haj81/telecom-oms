package com.telecom.oms.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product extends AuditableEntity {

    @Id
    @Column(name = "product_code", length = 50)
    private String productCode;

    @Column(name = "product_desc", nullable = false, length = 500)
    private String productDesc;
    
    @Column(name = "crm_product_code", length = 50)
    private String crmProductCode;
    
    @Column(name = "is_active")
    private Boolean isActive = true;

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductDesc() {
        return productDesc;
    }

    public void setProductDesc(String productDesc) {
        this.productDesc = productDesc;
    }

    public String getCrmProductCode() {
        return crmProductCode;
    }

    public void setCrmProductCode(String crmProductCode) {
        this.crmProductCode = crmProductCode;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
