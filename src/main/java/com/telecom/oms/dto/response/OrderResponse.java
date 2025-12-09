package com.telecom.oms.dto.response;

public class OrderResponse {
    private String requestId;
    private String status;
    private String message;
    private String estimatedCompletionTime;

    public OrderResponse() {}
    public OrderResponse(String requestId, String status, String message, String estimatedCompletionTime) {
        this.requestId = requestId;
        this.status = status;
        this.message = message;
        this.estimatedCompletionTime = estimatedCompletionTime;
    }

    public static Builder builder() { return new Builder(); }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getEstimatedCompletionTime() { return estimatedCompletionTime; }
    public void setEstimatedCompletionTime(String estimatedCompletionTime) { this.estimatedCompletionTime = estimatedCompletionTime; }

    public static class Builder {
        private String requestId;
        private String status;
        private String message;
        private String estimatedCompletionTime;
        public Builder requestId(String requestId) { this.requestId = requestId; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder estimatedCompletionTime(String estimatedCompletionTime) { this.estimatedCompletionTime = estimatedCompletionTime; return this; }
        public OrderResponse build() { return new OrderResponse(requestId, status, message, estimatedCompletionTime); }
    }
}
