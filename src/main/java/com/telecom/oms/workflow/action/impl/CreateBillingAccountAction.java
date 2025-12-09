package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import com.telecom.oms.service.integration.TransactionLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("createBillingAccountAction")
public class CreateBillingAccountAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(CreateBillingAccountAction.class);

    private final TransactionLogService transactionLogService;
    private final ObjectMapper objectMapper;

    public CreateBillingAccountAction(TransactionLogService transactionLogService, ObjectMapper objectMapper) {
        this.transactionLogService = transactionLogService;
        this.objectMapper = objectMapper;
    }

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing CreateBillingAccountAction for request: {}", context.getRequest().getRequestId());
        long startTime = System.currentTimeMillis();
        String requestPayload = null;
        String responsePayload = null;
        String status = "FAILED";
        String errorMessage = null;
        
        try {
            com.telecom.oms.integration.dto.billing.BillingAccountRequest dto = new com.telecom.oms.integration.dto.billing.BillingAccountRequest();
            dto.setCrmCustomerId(context.getRequest().getPartyId());
            dto.setAccountName("Account for " + context.getRequest().getPartyId());
            dto.setCurrency("USD");
            dto.setBillDay("1");
            dto.setPaymentMethod("POSTPAID");

            requestPayload = objectMapper.writeValueAsString(dto);

            com.telecom.oms.integration.IntegrationRequest request = com.telecom.oms.integration.IntegrationRequest.builder()
                    .requestId(context.getRequest().getRequestId())
                    .systemName("BILLING")
                    .method("POST")
                    .endpoint("/accounts")
                    .payload(dto)
                    .build();
            
            log.info("Built Billing Request payload: {}", dto);

            // Simulate receiving response
            com.telecom.oms.integration.dto.billing.BillingAccountResponse responseDto = new com.telecom.oms.integration.dto.billing.BillingAccountResponse();
            responseDto.setAccountId("BILL_" + System.currentTimeMillis());
            responseDto.setStatus("ACTIVE");
            responseDto.setCreditLimit(100.00);
            responseDto.setNextBillDate("2026-01-01");
            
            responsePayload = objectMapper.writeValueAsString(responseDto);
            status = "SUCCESS";

            log.info("Received Billing Response: accountId={}", responseDto.getAccountId());

            return ActionResult.builder()
                    .success(true)
                    .resultCode("SUCCESS")
                    .message("Billing Account created")
                    .outputData(java.util.Map.of(
                        "billingAccountId", responseDto.getAccountId(),
                        "billingStatus", responseDto.getStatus(),
                        "creditLimit", responseDto.getCreditLimit()
                    ))
                    .build();

        } catch (Exception e) {
             log.error("Failed to create billing account", e);
             errorMessage = e.getMessage();
             status = "FAILED";
             return ActionResult.builder().success(false).resultCode("FAILED").message(e.getMessage()).build();
        } finally {
            transactionLogService.logTransaction(
                context.getRequest().getRequestId(),
                "BILLING",
                requestPayload,
                responsePayload,
                status,
                errorMessage,
                System.currentTimeMillis() - startTime
            );
        }
    }
}
