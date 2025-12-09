package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("cancelCRMOrderAction")
public class CancelCRMOrderAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(CancelCRMOrderAction.class);

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing CancelCRMOrderAction for request: {}", context.getRequest().getRequestId());
        return ActionResult.builder()
                .success(true)
                .resultCode("SUCCESS")
                .message("CRM Order cancelled")
                .build();
    }
}
