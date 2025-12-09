package com.telecom.oms.service.workflow;

import com.telecom.oms.domain.entity.Request;
import com.telecom.oms.domain.repository.RequestRepository;
import com.telecom.oms.workflow.engine.FlowEngine;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkflowExecutionService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(WorkflowExecutionService.class);

    private final RequestRepository requestRepository;
    private final FlowEngine flowEngine;

    public WorkflowExecutionService(RequestRepository requestRepository, FlowEngine flowEngine) {
        this.requestRepository = requestRepository;
        this.flowEngine = flowEngine;
    }

    @Transactional
    public void executeWorkflow(String requestId) {
        log.info("Starting workflow execution for request: {}", requestId);
        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found: " + requestId));

        try {
            flowEngine.processNextState(request);
        } catch (Exception e) {
            log.error("Workflow execution failed", e);
            request.setStatus("FAILED");
            request.setResponsePayload(java.util.Collections.singletonMap("error", e.getMessage()));
            requestRepository.save(request);
        }
    }
}
