package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import com.telecom.oms.service.integration.TransactionLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("createCRMOrderAction")
public class CreateCRMOrderAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(CreateCRMOrderAction.class);

    private final TransactionLogService transactionLogService;
    private final ObjectMapper objectMapper;
    private String correlationId;

    public CreateCRMOrderAction(TransactionLogService transactionLogService, ObjectMapper objectMapper) {
        this.transactionLogService = transactionLogService;
        this.objectMapper = objectMapper;
    }

    /**
     * Gets the correlation ID.
     * 
     * @return the correlation ID
     */
    public String getCorrelationId() {
        return correlationId;
    }

    /**
     * Sets the correlation ID.
     * 
     * @param correlationId the correlation ID to set
     */
    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing CreateCRMOrderAction for request: {}", context.getRequest().getRequestId());
        long startTime = System.currentTimeMillis();
        String requestPayload = null;
        String responsePayload = null;
        String status = "FAILED";
        String errorMessage = null;
        
        try {
            com.telecom.oms.integration.dto.crm.CrmOrderRequest dto = new com.telecom.oms.integration.dto.crm.CrmOrderRequest();
            dto.setExternalOrderId(context.getRequest().getRequestId());
            dto.setCustomerId(context.getRequest().getPartyId());
            dto.setOrderType(context.getRequest().getOperation().getOperationCode());
            dto.setChannel(context.getRequest().getChannel().getChannelCode());
            this.correlationId = context.getRequest().getCorrelationId(); // Set correlation ID from the request model
            dto.setCorrelationId(this.correlationId); // Set correlation ID in the DTO
            // Add dummy item
            com.telecom.oms.integration.dto.crm.CrmOrderRequest.CrmOrderItem item = new com.telecom.oms.integration.dto.crm.CrmOrderRequest.CrmOrderItem();
            item.setProductCode(context.getRequest().getFlow().getProduct().getProductCode());
            item.setAction("ADD");
            item.setQuantity(1);
            dto.setItems(java.util.Collections.singletonList(item));

            requestPayload = objectMapper.writeValueAsString(dto);

            com.telecom.oms.integration.IntegrationRequest request = com.telecom.oms.integration.IntegrationRequest.builder()
                    .requestId(context.getRequest().getRequestId())
                    .systemName("CRM")
                    .method("POST")
                    .endpoint("/orders")
                    .payload(dto)
                    .build();
            
            log.info("Built CRM Request payload: {}", dto);

            // Simulate receiving response
            com.telecom.oms.integration.dto.crm.CrmOrderResponse responseDto = new com.telecom.oms.integration.dto.crm.CrmOrderResponse();
            responseDto.setCrmOrderId("CRM_" + System.currentTimeMillis());
            responseDto.setExternalOrderId(context.getRequest().getRequestId());
            responseDto.setStatus("COMPLETED");
            responseDto.setMessage("Order created successfully in CRM");
            
            responsePayload = objectMapper.writeValueAsString(responseDto);
            status = "SUCCESS";

            log.info("Received CRM Order Response: id={}, status={}", responseDto.getCrmOrderId(), responseDto.getStatus());

            return ActionResult.builder()
                    .success(true)
                    .resultCode("SUCCESS")
                    .message(responseDto.getMessage())
                    .outputData(java.util.Collections.singletonMap("crmOrderId", responseDto.getCrmOrderId()))
                    .build();

        } catch (Exception e) {
             log.error("Failed to create CRM order", e);
             errorMessage = e.getMessage();
             status = "FAILED";
             return ActionResult.builder().success(false).resultCode("FAILED").message(e.getMessage()).build();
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