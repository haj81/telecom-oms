package com.telecom.oms.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "channel")
public class Channel extends AuditableEntity {

    @Id
    @Column(name = "channel_code", length = 50)
    private String channelCode;

    @Column(name = "name", nullable = false, length = 200)
    private String name;
    
    @Column(name = "is_active")
    private Boolean isActive = true;

    public String getChannelCode() { return channelCode; }
    public void setChannelCode(String channelCode) { this.channelCode = channelCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
