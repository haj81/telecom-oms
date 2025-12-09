package com.telecom.oms.workflow.action;

import com.telecom.oms.domain.entity.FlowState;
import com.telecom.oms.domain.entity.Request;

import java.util.Map;

public interface WorkflowAction {
    
    ActionResult execute(ActionContext context);
    
    class ActionContext {
        private Request request;
        private FlowState currentState;
        private Map<String, String> parameters;

        public ActionContext() {}
        public ActionContext(Request request, FlowState currentState, Map<String, String> parameters) {
            this.request = request;
            this.currentState = currentState;
            this.parameters = parameters;
        }

        public static Builder builder() { return new Builder(); }

        public Request getRequest() { return request; }
        public void setRequest(Request request) { this.request = request; }
        public FlowState getCurrentState() { return currentState; }
        public void setCurrentState(FlowState currentState) { this.currentState = currentState; }
        public Map<String, String> getParameters() { return parameters; }
        public void setParameters(Map<String, String> parameters) { this.parameters = parameters; }

        public static class Builder {
            private Request request;
            private FlowState currentState;
            private Map<String, String> parameters;
            public Builder request(Request request) { this.request = request; return this; }
            public Builder currentState(FlowState currentState) { this.currentState = currentState; return this; }
            public Builder parameters(Map<String, String> parameters) { this.parameters = parameters; return this; }
            public ActionContext build() { return new ActionContext(request, currentState, parameters); }
        }
    }
    
    class ActionResult {
        private boolean success;
        private String resultCode; 
        private String message;
        private Map<String, Object> outputData;

        public ActionResult() {}
        public ActionResult(boolean success, String resultCode, String message, Map<String, Object> outputData) {
            this.success = success;
            this.resultCode = resultCode;
            this.message = message;
            this.outputData = outputData;
        }

        public static Builder builder() { return new Builder(); }

        public boolean isSuccess() { return success; }
        public void setSuccess(boolean success) { this.success = success; }
        public String getResultCode() { return resultCode; }
        public void setResultCode(String resultCode) { this.resultCode = resultCode; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public Map<String, Object> getOutputData() { return outputData; }
        public void setOutputData(Map<String, Object> outputData) { this.outputData = outputData; }

        public static class Builder {
            private boolean success;
            private String resultCode;
            private String message;
            private Map<String, Object> outputData;
            public Builder success(boolean success) { this.success = success; return this; }
            public Builder resultCode(String resultCode) { this.resultCode = resultCode; return this; }
            public Builder message(String message) { this.message = message; return this; }
            public Builder outputData(Map<String, Object> outputData) { this.outputData = outputData; return this; }
            public ActionResult build() { return new ActionResult(success, resultCode, message, outputData); }
        }
    }
}
