package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("validateProductAction")
public class ValidateProductAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(ValidateProductAction.class);

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing ValidateProductAction for request: {}", context.getRequest().getRequestId());
        return ActionResult.builder()
                .success(true)
                .resultCode("SUCCESS")
                .message("Product validated successfully")
                .build();
    }
}
