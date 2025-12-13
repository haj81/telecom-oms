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
     * Example method that uses correlationId.
     *
     * @throws WorkflowException if an error occurs during processing
     */
    public void processOrder() throws WorkflowException {
        // Implementation that uses correlationId
        if (correlationId == null || correlationId.isEmpty()) {
            throw new WorkflowException("Correlation ID cannot be null or empty");
        }
        // Existing logic...
    }
}