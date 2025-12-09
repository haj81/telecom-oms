package com.telecom.oms.service.integration;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.telecom.oms.domain.entity.Request;
import com.telecom.oms.domain.entity.TransactionLog;
import com.telecom.oms.domain.repository.RequestRepository;
import com.telecom.oms.domain.repository.TransactionLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class TransactionLogService {

    private static final Logger log = LoggerFactory.getLogger(TransactionLogService.class);

    private final TransactionLogRepository transactionLogRepository;
    private final RequestRepository requestRepository;
    private final ObjectMapper objectMapper;

    public TransactionLogService(TransactionLogRepository transactionLogRepository, RequestRepository requestRepository, ObjectMapper objectMapper) {
        this.transactionLogRepository = transactionLogRepository;
        this.requestRepository = requestRepository;
        this.objectMapper = objectMapper;
    }

    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logTransaction(String requestId, String systemName, String requestPayload, String responsePayload, String status, String errorMessage, long executionTimeMs) {
        log.info("Logging transaction for request: {}, system: {}", requestId, systemName);
        
        try {
            Request request = requestRepository.findById(requestId).orElse(null);
            if (request == null) {
                log.warn("Request not found for transaction log: {}", requestId);
                return;
            }

            TransactionLog logEntry = new TransactionLog();
            logEntry.setRequest(request);
            logEntry.setSystemName(systemName);
            logEntry.setStatus(status);
            logEntry.setErrorMessage(errorMessage);
            logEntry.setExecutionTimeMs((int) executionTimeMs);
            
            try {
                if (requestPayload != null && !requestPayload.isEmpty()) {
                    logEntry.setRequestPayload(objectMapper.readValue(requestPayload, Map.class));
                }
                if (responsePayload != null && !responsePayload.isEmpty()) {
                    logEntry.setResponsePayload(objectMapper.readValue(responsePayload, Map.class));
                }
            } catch (JsonProcessingException e) {
                log.warn("Failed to parse payload as JSON for transaction log", e);
                if (requestPayload != null) logEntry.setRequestPayload(java.util.Collections.singletonMap("raw_content", requestPayload));
                if (responsePayload != null) logEntry.setResponsePayload(java.util.Collections.singletonMap("raw_content", responsePayload));
            }

            transactionLogRepository.save(logEntry);
            
        } catch (Exception e) {
            log.error("Failed to save transaction log", e);
        }
    }
}
