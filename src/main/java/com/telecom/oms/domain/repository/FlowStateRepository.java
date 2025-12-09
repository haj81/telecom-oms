package com.telecom.oms.domain.repository;

import com.telecom.oms.domain.entity.FlowState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FlowStateRepository extends JpaRepository<FlowState, Integer> {
    
    List<FlowState> findByFlowFlowCode(String flowCode);
    
    Optional<FlowState> findByFlowFlowCodeAndStateIdAndResultCode(String flowCode, String stateId, String resultCode);
    
    // For finding initial state, traditionally stateId='START'
    List<FlowState> findByFlowFlowCodeAndStateId(String flowCode, String stateId);
}
