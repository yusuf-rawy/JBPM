package com.example.purchase;

import java.io.Serializable;

/**
 * Simple DTO used as a jBPM process variable.
 * It intentionally contains only data, getters, and setters.
 */
public class PurchaseRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String requestId;
    private String employeeName;
    private String itemName;
    private Double amount;
    private Boolean managerApproved;
    private Boolean financeApproved;
    private String status;

    public PurchaseRequest() {
    }

    public PurchaseRequest(String requestId, String employeeName, String itemName, Double amount) {
        this.requestId = requestId;
        this.employeeName = employeeName;
        this.itemName = itemName;
        this.amount = amount;
        this.status = "SUBMITTED";
        this.managerApproved = Boolean.FALSE;
        this.financeApproved = Boolean.FALSE;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Boolean getManagerApproved() {
        return managerApproved;
    }

    public void setManagerApproved(Boolean managerApproved) {
        this.managerApproved = managerApproved;
    }

    public Boolean getFinanceApproved() {
        return financeApproved;
    }

    public void setFinanceApproved(Boolean financeApproved) {
        this.financeApproved = financeApproved;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PurchaseRequest{" +
                "requestId='" + requestId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", itemName='" + itemName + '\'' +
                ", amount=" + amount +
                ", managerApproved=" + managerApproved +
                ", financeApproved=" + financeApproved +
                ", status='" + status + '\'' +
                '}';
    }
}
