package com.telecom.oms.integration;

public interface ExternalSystemClient {
    
    /**
     * Executes a call to the external system.
     * @param request The integration request details
     * @return The integration response
     */
    IntegrationResponse call(IntegrationRequest request);
    
    /**
     * Returns the unique name of the system (e.g., "CRM", "BILLING").
     * @return System name
     */
    String getSystemName();
}
