package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.integration.crm.CRMClient;
import com.telecom.oms.workflow.action.WorkflowAction;
import com.telecom.oms.service.integration.TransactionLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("validateCustomerAction")
public class ValidateCustomerAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(ValidateCustomerAction.class);

    private final CRMClient crmClient;
    private final TransactionLogService transactionLogService;
    private final ObjectMapper objectMapper;

    public ValidateCustomerAction(CRMClient crmClient, TransactionLogService transactionLogService, ObjectMapper objectMapper) {
        this.crmClient = crmClient;
        this.transactionLogService = transactionLogService;
        this.objectMapper = objectMapper;
    }

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing ValidateCustomerAction for request: {}", context.getRequest().getRequestId());
        long startTime = System.currentTimeMillis();
        String requestPayload = null;
        String responsePayload = null;
        String status = "FAILED";
        String errorMessage = null;

        String partyId = context.getRequest().getPartyId();
        
        try {
            // Build DTO
            com.telecom.oms.integration.dto.crm.CrmCustomerRequest dto = new com.telecom.oms.integration.dto.crm.CrmCustomerRequest();
            dto.setCustomerId(partyId);
            
            // Serialize Request Payload
            requestPayload = objectMapper.writeValueAsString(dto);

            // Simulate external call
            com.telecom.oms.integration.IntegrationRequest request = com.telecom.oms.integration.IntegrationRequest.builder()
                    .requestId(context.getRequest().getRequestId())
                    .systemName("CRM")
                    .method("GET")
                    .endpoint("/customers/" + partyId)
                    .payload(dto) 
                    .build();
            
            crmClient.call(request);
            
            // Simulate receiving response
            com.telecom.oms.integration.dto.crm.CrmCustomerResponse responseDto = new com.telecom.oms.integration.dto.crm.CrmCustomerResponse();
            responseDto.setCustomerId(partyId);
            responseDto.setStatus("ACTIVE");
            responseDto.setSegment("GOLD");
            responseDto.setCreditScore("750");
            
            // Serialize Response Payload
            responsePayload = objectMapper.writeValueAsString(responseDto);
            status = "SUCCESS";

            log.info("Received CRM Response: status={}, segment={}", responseDto.getStatus(), responseDto.getSegment());

            return ActionResult.builder()
                    .success(true)
                    .resultCode("SUCCESS")
                    .message("Customer validated successfully")
                    .outputData(java.util.Map.of(
                        "customerStatus", responseDto.getStatus(),
                        "customerSegment", responseDto.getSegment(),
                        "creditScore", responseDto.getCreditScore()
                    ))
                    .build();
        } catch (Exception e) {
            log.error("Validation failed", e);
            errorMessage = e.getMessage();
            status = "FAILED";
            return ActionResult.builder()
                    .success(false)
                    .resultCode("FAILED")
                    .message("Customer validation failed: " + e.getMessage())
                    .build();
        } finally {
            transactionLogService.logTransaction(
                context.getRequest().getRequestId(),
                "CRM",
                requestPayload,
                responsePayload,
                status,
                errorMessage,
                System.currentTimeMillis() - startTime
            );
        }
    }
}
