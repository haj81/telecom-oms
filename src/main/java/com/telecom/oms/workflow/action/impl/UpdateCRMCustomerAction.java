package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("updateCRMCustomerAction")
public class UpdateCRMCustomerAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(UpdateCRMCustomerAction.class);

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing UpdateCRMCustomerAction for request: {}", context.getRequest().getRequestId());
        return ActionResult.builder()
                .success(true)
                .resultCode("SUCCESS")
                .message("CRM Customer updated")
                .build();
    }
}
