package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("reserveInventoryAction")
public class ReserveInventoryAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(ReserveInventoryAction.class);

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing ReserveInventoryAction for request: {}", context.getRequest().getRequestId());
        return ActionResult.builder()
                .success(true)
                .resultCode("SUCCESS")
                .message("Inventory reserved successfully")
                .build();
    }
}
