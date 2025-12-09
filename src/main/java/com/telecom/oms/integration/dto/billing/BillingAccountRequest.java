package com.telecom.oms.integration.dto.billing;

public class BillingAccountRequest {
    private String crmCustomerId;
    private String accountName;
    private String billingAddress;
    private String email;
    private String currency; // USD, EUR
    private String billDay; // 1, 15, etc.
    private String paymentMethod; // CREDIT_CARD, DIRECT_DEBIT

    public BillingAccountRequest() {}

    public BillingAccountRequest(String crmCustomerId, String accountName, String billingAddress, String email, String currency, String billDay, String paymentMethod) {
        this.crmCustomerId = crmCustomerId;
        this.accountName = accountName;
        this.billingAddress = billingAddress;
        this.email = email;
        this.currency = currency;
        this.billDay = billDay;
        this.paymentMethod = paymentMethod;
    }

    public String getCrmCustomerId() { return crmCustomerId; }
    public void setCrmCustomerId(String crmCustomerId) { this.crmCustomerId = crmCustomerId; }
    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    public String getBillingAddress() { return billingAddress; }
    public void setBillingAddress(String billingAddress) { this.billingAddress = billingAddress; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getBillDay() { return billDay; }
    public void setBillDay(String billDay) { this.billDay = billDay; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}
