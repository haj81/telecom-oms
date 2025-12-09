package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "action_parameter")
public class ActionParameter extends AuditableEntity {

    @Id
    @Column(name = "action_parameter_code", length = 50)
    private String actionParameterCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "action_code", nullable = false)
    private Action action;

    @Column(name = "action_parameter_name", nullable = false, length = 200)
    private String actionParameterName;

    public String getActionParameterCode() { return actionParameterCode; }
    public void setActionParameterCode(String actionParameterCode) { this.actionParameterCode = actionParameterCode; }
    public Action getAction() { return action; }
    public void setAction(Action action) { this.action = action; }
    public String getActionParameterName() { return actionParameterName; }
    public void setActionParameterName(String actionParameterName) { this.actionParameterName = actionParameterName; }
}
