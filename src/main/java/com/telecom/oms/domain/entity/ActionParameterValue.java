package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "action_parameter_value")
public class ActionParameterValue extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "value_id")
    private Integer valueId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "action_parameter_code", nullable = false)
    private ActionParameter actionParameter;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_id")
    private FlowState flowState;
    
    @Column(name = "value", length = 2000)
    private String value;

    public Integer getValueId() { return valueId; }
    public void setValueId(Integer valueId) { this.valueId = valueId; }
    public ActionParameter getActionParameter() { return actionParameter; }
    public void setActionParameter(ActionParameter actionParameter) { this.actionParameter = actionParameter; }
    public FlowState getFlowState() { return flowState; }
    public void setFlowState(FlowState flowState) { this.flowState = flowState; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
