package src.model.finance;

import java.io.Serializable;

public class Fine implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String fineId;
    private String transactionId;
    private String memberId;
    private double amount;
    private String reason;
    private String issuedDate;
    private String dueDate;
    private String status;
    
    public Fine(String fineId, String transactionId, String memberId, double amount, String reason) {
        this.fineId = fineId;
        this.transactionId = transactionId;
        this.memberId = memberId;
        this.amount = amount;
        this.reason = reason;
        this.issuedDate = java.time.LocalDate.now().toString();
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public String getFineId() { return fineId; }
    
    public String getTransactionId() { return transactionId; }
    
    public String getMemberId() { return memberId; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public String getIssuedDate() { return issuedDate; }
    
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Fine{" +
                "fineId='" + fineId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", amount=" + amount +
                ", reason='" + reason + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
