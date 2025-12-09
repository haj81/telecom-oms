package com.telecom.oms.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "flow_state", uniqueConstraints = {
    @UniqueConstraint(name = "uk_flow_state", columnNames = {"flow_code", "state_id", "result_code"})
})
public class FlowState {

    @Column(name = "created_date")
    private java.time.LocalDateTime createdDate;

    @PrePersist
    public void onCreate() {
        this.createdDate = java.time.LocalDateTime.now();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flow_state_id")
    private Integer flowStateId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flow_code", nullable = false)
    private Flow flow;

    @Column(name = "state_id", nullable = false, length = 50)
    private String stateId;

    @Column(name = "next_state_id", length = 50)
    private String nextStateId;

    @Column(name = "result_code", length = 50)
    private String resultCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "action_code", nullable = false)
    private Action action;

    @Column(name = "sequence_order")
    private Integer sequenceOrder;

    // Getters and Setters
    public Integer getFlowStateId() { return flowStateId; }
    public void setFlowStateId(Integer flowStateId) { this.flowStateId = flowStateId; }

    public Flow getFlow() { return flow; }
    public void setFlow(Flow flow) { this.flow = flow; }

    public String getStateId() { return stateId; }
    public void setStateId(String stateId) { this.stateId = stateId; }

    public String getNextStateId() { return nextStateId; }
    public void setNextStateId(String nextStateId) { this.nextStateId = nextStateId; }

    public String getResultCode() { return resultCode; }
    public void setResultCode(String resultCode) { this.resultCode = resultCode; }

    public Action getAction() { return action; }
    public void setAction(Action action) { this.action = action; }

    public Integer getSequenceOrder() { return sequenceOrder; }
    public void setSequenceOrder(Integer sequenceOrder) { this.sequenceOrder = sequenceOrder; }
}
