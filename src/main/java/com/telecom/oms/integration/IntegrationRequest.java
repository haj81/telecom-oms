package com.telecom.oms.integration;

import java.util.Map;

public class IntegrationRequest {
    private String requestId;
    private String systemName;
    private String endpoint;
    private String method;
    private Object payload;
    private Map<String, String> headers;

    public IntegrationRequest() {}
    public IntegrationRequest(String requestId, String systemName, String endpoint, String method, Object payload, Map<String, String> headers) {
        this.requestId = requestId;
        this.systemName = systemName;
        this.endpoint = endpoint;
        this.method = method;
        this.payload = payload;
        this.headers = headers;
    }

    public static Builder builder() { return new Builder(); }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getSystemName() { return systemName; }
    public void setSystemName(String systemName) { this.systemName = systemName; }

    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public Object getPayload() { return payload; }
    public void setPayload(Object payload) { this.payload = payload; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }

    public static class Builder {
        private String requestId;
        private String systemName;
        private String endpoint;
        private String method;
        private Object payload;
        private Map<String, String> headers;

        public Builder requestId(String requestId) { this.requestId = requestId; return this; }
        public Builder systemName(String systemName) { this.systemName = systemName; return this; }
        public Builder endpoint(String endpoint) { this.endpoint = endpoint; return this; }
        public Builder method(String method) { this.method = method; return this; }
        public Builder payload(Object payload) { this.payload = payload; return this; }
        public Builder headers(Map<String, String> headers) { this.headers = headers; return this; }
        public IntegrationRequest build() { return new IntegrationRequest(requestId, systemName, endpoint, method, payload, headers); }
    }
}
