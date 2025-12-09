package com.telecom.oms.integration.dto.billing;

public class BillingAccountResponse {
    private String accountId;
    private String status; // ACTIVE
    private double creditLimit;
    private String nextBillDate;
    
    public BillingAccountResponse() {}
    
    public BillingAccountResponse(String accountId, String status, double creditLimit, String nextBillDate) {
        this.accountId = accountId;
        this.status = status;
        this.creditLimit = creditLimit;
        this.nextBillDate = nextBillDate;
    }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getCreditLimit() { return creditLimit; }
    public void setCreditLimit(double creditLimit) { this.creditLimit = creditLimit; }
    public String getNextBillDate() { return nextBillDate; }
    public void setNextBillDate(String nextBillDate) { this.nextBillDate = nextBillDate; }
}
