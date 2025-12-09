package com.telecom.oms.messaging.consumer;

import com.telecom.oms.service.workflow.WorkflowExecutionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executor;

@Component
public class OrderProcessingConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderProcessingConsumer.class);

    private final WorkflowExecutionService workflowExecutionService;
    private final Executor taskExecutor;

    public OrderProcessingConsumer(WorkflowExecutionService workflowExecutionService, Executor taskExecutor) {
        this.workflowExecutionService = workflowExecutionService;
        this.taskExecutor = taskExecutor;
    }

    @JmsListener(destination = "${app.queue.processing}")
    public void receiveMessage(String requestId) {
        log.info("Received processing message for request: {}", requestId);
        taskExecutor.execute(() -> {
            try {
                // Add Request ID to MDC for this async thread
                org.slf4j.MDC.put("requestId", requestId);
                workflowExecutionService.executeWorkflow(requestId);
            } catch (Exception e) {
                log.error("Error processing request id: " + requestId, e);
            } finally {
                // Clear MDC after processing
                org.slf4j.MDC.clear();
            }
        });
    }
}
