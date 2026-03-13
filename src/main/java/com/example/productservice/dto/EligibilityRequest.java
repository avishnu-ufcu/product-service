package com.example.productservice.dto;

public class EligibilityRequest {
    private String customerId;
    private double income;
    private String residencyStatus;

    public EligibilityRequest() {}

    public EligibilityRequest(String customerId, double income, String residencyStatus) {
        this.customerId = customerId;
        this.income = income;
        this.residencyStatus = residencyStatus;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        this.income = income;
    }

    public String getResidencyStatus() {
        return residencyStatus;
    }

    public void setResidencyStatus(String residencyStatus) {
        this.residencyStatus = residencyStatus;
    }
}
