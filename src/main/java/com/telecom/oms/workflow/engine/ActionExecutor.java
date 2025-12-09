package com.telecom.oms.workflow.engine;

import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class ActionExecutor {

    private static final Logger log = LoggerFactory.getLogger(ActionExecutor.class);

    private final ApplicationContext applicationContext;
    private final com.telecom.oms.service.integration.TransactionLogService transactionLogService;
    private final com.fasterxml.jackson.databind.ObjectMapper objectMapper;

    public ActionExecutor(ApplicationContext applicationContext, 
                         com.telecom.oms.service.integration.TransactionLogService transactionLogService,
                         com.fasterxml.jackson.databind.ObjectMapper objectMapper) {
        this.applicationContext = applicationContext;
        this.transactionLogService = transactionLogService;
        this.objectMapper = objectMapper;
    }

    public WorkflowAction.ActionResult executeAction(String actionBeanName, WorkflowAction.ActionContext context) {
        log.info("Executing action: {} for request: {}", actionBeanName, context.getRequest().getRequestId());
        long startTime = System.currentTimeMillis();
        WorkflowAction.ActionResult result = null;
        
        try {
            WorkflowAction action = applicationContext.getBean(actionBeanName, WorkflowAction.class);
            result = action.execute(context);
            return result;
        } catch (Exception e) {
            log.error("Action execution failed", e);
            result = WorkflowAction.ActionResult.builder()
                    .success(false)
                    .resultCode("ERROR")
                    .message(e.getMessage())
                    .build();
            return result;
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            String requestPayload = null;
            String responsePayload = null;
            try {
                 // Try to serialize request payload if available in context
                 if (context.getRequest().getRequestPayload() != null) {
                     requestPayload = objectMapper.writeValueAsString(context.getRequest().getRequestPayload());
                 }
                 if (result != null && result.getOutputData() != null) {
                     responsePayload = objectMapper.writeValueAsString(result.getOutputData());
                 }
            } catch (Exception ignored) {}

            // transactionLogService.logTransaction call removed to allow specific logging in actions
            // Log only if error for auditing (optional, or just remove)
            if (result != null && !result.isSuccess()) {
                log.error("Action {} failed with message: {}", actionBeanName, result.getMessage());
            }
        }
    }
}
