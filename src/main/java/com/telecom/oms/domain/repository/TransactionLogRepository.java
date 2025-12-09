package com.telecom.oms.domain.repository;

import com.telecom.oms.domain.entity.TransactionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionLogRepository extends JpaRepository<TransactionLog, Integer> {
    
    List<TransactionLog> findByRequestRequestId(String requestId);
    
    List<TransactionLog> findBySystemName(String systemName);
}
