package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.WorkflowAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("generateInvoiceAction")
public class GenerateInvoiceAction implements WorkflowAction {

    private static final Logger log = LoggerFactory.getLogger(GenerateInvoiceAction.class);

    @Override
    public ActionResult execute(ActionContext context) {
        log.info("Executing GenerateInvoiceAction for request: {}", context.getRequest().getRequestId());
        return ActionResult.builder()
                .success(true)
                .resultCode("SUCCESS")
                .message("Invoice generated")
                .build();
    }
}
