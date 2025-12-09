package com.telecom.oms.integration;

public class IntegrationResponse {
    private boolean success;
    private String resultCode;
    private String rawResponse;
    private String errorMessage;
    private Object data;

    public IntegrationResponse() {}
    public IntegrationResponse(boolean success, String resultCode, String rawResponse, String errorMessage, Object data) {
        this.success = success;
        this.resultCode = resultCode;
        this.rawResponse = rawResponse;
        this.errorMessage = errorMessage;
        this.data = data;
    }

    public static Builder builder() { return new Builder(); }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getResultCode() { return resultCode; }
    public void setResultCode(String resultCode) { this.resultCode = resultCode; }

    public String getRawResponse() { return rawResponse; }
    public void setRawResponse(String rawResponse) { this.rawResponse = rawResponse; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }

    public static class Builder {
        private boolean success;
        private String resultCode;
        private String rawResponse;
        private String errorMessage;
        private Object data;

        public Builder success(boolean success) { this.success = success; return this; }
        public Builder resultCode(String resultCode) { this.resultCode = resultCode; return this; }
        public Builder rawResponse(String rawResponse) { this.rawResponse = rawResponse; return this; }
        public Builder errorMessage(String errorMessage) { this.errorMessage = errorMessage; return this; }
        public Builder data(Object data) { this.data = data; return this; }
        public IntegrationResponse build() { return new IntegrationResponse(success, resultCode, rawResponse, errorMessage, data); }
    }
}
