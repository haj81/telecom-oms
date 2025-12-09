package com.telecom.oms.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "action")
public class Action extends AuditableEntity {

    @Id
    @Column(name = "action_code", length = 50)
    private String actionCode;

    @Column(name = "action_name", nullable = false, length = 200)
    private String actionName;

    @Column(name = "implementation_class_path", nullable = false, length = 500)
    private String implementationClassPath;

    public String getActionCode() { return actionCode; }
    public void setActionCode(String actionCode) { this.actionCode = actionCode; }

    public String getActionName() { return actionName; }
    public void setActionName(String actionName) { this.actionName = actionName; }

    public String getImplementationClassPath() { return implementationClassPath; }
    public void setImplementationClassPath(String implementationClassPath) { this.implementationClassPath = implementationClassPath; }
}
