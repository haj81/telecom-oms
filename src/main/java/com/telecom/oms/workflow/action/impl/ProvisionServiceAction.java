package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import com.telecom.oms.service.integration.TransactionLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("provisionServiceAction")
public class ProvisionServiceAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(ProvisionServiceAction.class);

    private final TransactionLogService transactionLogService;
    private final ObjectMapper objectMapper;

    public ProvisionServiceAction(TransactionLogService transactionLogService, ObjectMapper objectMapper) {
        this.transactionLogService = transactionLogService;
        this.objectMapper = objectMapper;
    }

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing ProvisionServiceAction for request: {}", context.getRequest().getRequestId());
        long startTime = System.currentTimeMillis();
        String requestPayload = null;
        String responsePayload = null;
        String status = "FAILED";
        String errorMessage = null;
        
        try {
            com.telecom.oms.integration.dto.provisioning.ProvisioningRequest dto = new com.telecom.oms.integration.dto.provisioning.ProvisioningRequest();
            dto.setRequestId(context.getRequest().getRequestId());
            dto.setStatus("ACTIVE");
            dto.setServiceProfile("STANDARD");
            // Assuming MSISDN/IMSI would come from Inventory allocation in previous steps
            // Here we just mock it or assume it's in the Request Payload map
            if (context.getRequest().getRequestPayload() != null) {
                 dto.setMsisdn((String) context.getRequest().getRequestPayload().getOrDefault("msisdn", "1234567890"));
            }
            
            requestPayload = objectMapper.writeValueAsString(dto);

            com.telecom.oms.integration.IntegrationRequest request = com.telecom.oms.integration.IntegrationRequest.builder()
                    .requestId(context.getRequest().getRequestId())
                    .systemName("PROVISIONING")
                    .method("POST")
                    .endpoint("/service/activate")
                    .payload(dto)
                    .build();
            
            log.info("Built Provisioning Request payload: {}", dto);

            // Simulate receiving response
            com.telecom.oms.integration.dto.provisioning.ProvisioningResponse responseDto = new com.telecom.oms.integration.dto.provisioning.ProvisioningResponse();
            responseDto.setRequestId(context.getRequest().getRequestId());
            responseDto.setStatus("SUCCESS");
            responseDto.setActivationDate(java.time.LocalDateTime.now().toString());
            responseDto.setActivatedFeatures(java.util.Map.of("VOLTE", "ENABLED", "5G", "ENABLED"));
            
            responsePayload = objectMapper.writeValueAsString(responseDto);
            status = "SUCCESS";

            log.info("Received Provisioning Response: status={}, features={}", responseDto.getStatus(), responseDto.getActivatedFeatures());

            return ActionResult.builder()
                    .success(true)
                    .resultCode("SUCCESS")
                    .message("Service provisioned")
                    .outputData(java.util.Map.of(
                        "provisioningStatus", responseDto.getStatus(),
                        "activationDate", responseDto.getActivationDate(),
                        "features", responseDto.getActivatedFeatures()
                    ))
                    .build();

        } catch (Exception e) {
             log.error("Failed to provision service", e);
             errorMessage = e.getMessage();
             status = "FAILED";
             return ActionResult.builder().success(false).resultCode("FAILED").message(e.getMessage()).build();
        } finally {
            transactionLogService.logTransaction(
                context.getRequest().getRequestId(),
                "PROVISIONING",
                requestPayload,
                responsePayload,
                status,
                errorMessage,
                System.currentTimeMillis() - startTime
            );
        }
    }
}
