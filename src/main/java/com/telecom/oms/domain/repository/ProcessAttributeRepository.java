package com.telecom.oms.domain.repository;

import com.telecom.oms.domain.entity.ProcessAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessAttributeRepository extends JpaRepository<ProcessAttribute, String> {
}
