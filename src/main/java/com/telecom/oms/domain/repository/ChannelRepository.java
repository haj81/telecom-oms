package com.telecom.oms.domain.repository;

import com.telecom.oms.domain.entity.Channel;
import com.telecom.oms.domain.entity.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChannelRepository extends JpaRepository<Channel, String> {}
