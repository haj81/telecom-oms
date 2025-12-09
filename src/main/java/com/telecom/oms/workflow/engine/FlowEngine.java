package com.telecom.oms.workflow.engine;

import com.telecom.oms.domain.entity.FlowState;
import com.telecom.oms.domain.entity.Request;
import com.telecom.oms.domain.repository.FlowStateRepository;
import com.telecom.oms.domain.repository.RequestRepository;
import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class FlowEngine {

    private static final Logger log = LoggerFactory.getLogger(FlowEngine.class);

    private final ActionExecutor actionExecutor;
    private final FlowStateRepository flowStateRepository;
    private final RequestRepository requestRepository;

    public FlowEngine(ActionExecutor actionExecutor, FlowStateRepository flowStateRepository, RequestRepository requestRepository) {
        this.actionExecutor = actionExecutor;
        this.flowStateRepository = flowStateRepository;
        this.requestRepository = requestRepository;
    }

    @Transactional
    public void processNextState(Request request) {
        String flowCode = request.getFlow().getFlowCode();
        String currentStateId = request.getCurrentState();

        FlowState flowState;

        if (currentStateId == null || "START".equals(currentStateId)) {
            flowState = flowStateRepository.findByFlowFlowCodeAndStateId(flowCode, "START").stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("Initial state START not found for flow: " + flowCode));
        } else {
            flowState = flowStateRepository.findByFlowFlowCodeAndStateId(flowCode, currentStateId)
                    .stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("State definition not found: " + currentStateId));
        }

        executeState(request, flowState);
    }

    private void executeState(Request request, FlowState stateConfig) {
        log.info("Processing state: {} for request: {}", stateConfig.getStateId(), request.getRequestId());
        
        if ("PENDING".equals(request.getStatus())) {
            request.setStatus("IN_PROGRESS");
            request.setCurrentState(stateConfig.getStateId());
            requestRepository.save(request);
        }

        String actionBeanName = stateConfig.getAction().getImplementationClassPath();
        WorkflowAction.ActionContext context = WorkflowAction.ActionContext.builder()
                .request(request)
                .currentState(stateConfig)
                .build();

        WorkflowAction.ActionResult result = actionExecutor.executeAction(actionBeanName, context);
        
        String resultCode = result.getResultCode(); 
        
        FlowState transitionConfig = flowStateRepository.findByFlowFlowCodeAndStateIdAndResultCode(
                request.getFlow().getFlowCode(), 
                stateConfig.getStateId(), 
                resultCode
        ).orElseThrow(() -> new RuntimeException("No transition found for State: " + stateConfig.getStateId() + " Result: " + resultCode));
        
        String nextStateId = transitionConfig.getNextStateId();
        
        if ("END".equals(nextStateId) || nextStateId == null) {
            completeFlow(request, "COMPLETED");
        } else if ("ERROR".equals(nextStateId)) {
             completeFlow(request, "FAILED");
        } else {
            transition(request, nextStateId);
        }
    }

    private void transition(Request request, String nextStateId) {
        log.info("Transitioning to next state: {}", nextStateId);
        request.setCurrentState(nextStateId);
        requestRepository.save(request);
        processNextState(request);
    }
    
    private void completeFlow(Request request, String status) {
        log.info("Flow completed with status: {}", status);
        request.setStatus(status);
        request.setCurrentState("END");
        request.setCompletedDate(java.time.LocalDateTime.now());
        requestRepository.save(request);
    }
}
