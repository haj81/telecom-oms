package com.telecom.oms.domain.repository;

import com.telecom.oms.domain.entity.Flow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FlowRepository extends JpaRepository<Flow, String> {
    
    // findById (flowCode) provided by JpaRepository
    
    Optional<Flow> findByProductAndOperationAndChannel(com.telecom.oms.domain.entity.Product product, com.telecom.oms.domain.entity.Operation operation, com.telecom.oms.domain.entity.Channel channel);
}
