package com.telecom.oms.workflow.action.impl;

import com.telecom.oms.workflow.action.Action;
import com.telecom.oms.workflow.exception.WorkflowException;

public class CreateCRMOrderAction implements Action {

    private String correlationId;

    // Existing fields and methods...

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
     * @param correlationId the new correlation ID
     */
    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    // Existing methods...

    /**
     * Executes the action to create a CRM order.
     *
     * @throws WorkflowException if an error occurs during the workflow
     */
    @Override
    public void execute() throws WorkflowException {
        // Implementation that uses correlationId
        // Example: log the correlationId or pass it to another service
    }

    // Other existing methods...
}