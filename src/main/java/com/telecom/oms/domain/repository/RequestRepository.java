package com.telecom.oms.domain.repository;

import com.telecom.oms.domain.entity.Request;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface RequestRepository extends JpaRepository<Request, String> {
    
    // findById (requestId) is provided by JpaRepository
    
    List<Request> findByPartyId(String partyId);
    
    List<Request> findByStatus(String status);
    
    List<Request> findByCreatedDateBetween(LocalDateTime startDate, LocalDateTime endDate);
}
