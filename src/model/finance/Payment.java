package src.model.finance;

import java.io.Serializable;

public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String paymentId;
    private String fineId;
    private String memberId;
    private double amount;
    private String paymentDate;
    private String paymentMethod;
    private String status;
    
    public Payment(String paymentId, String fineId, String memberId, double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.fineId = fineId;
        this.memberId = memberId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = java.time.LocalDate.now().toString();
        this.status = "COMPLETED";
    }
    
    // Getters and Setters
    public String getPaymentId() { return paymentId; }
    
    public String getFineId() { return fineId; }
    
    public String getMemberId() { return memberId; }
    
    public double getAmount() { return amount; }
    
    public String getPaymentDate() { return paymentDate; }
    
    public String getPaymentMethod() { return paymentMethod; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", amount=" + amount +
                ", paymentDate='" + paymentDate + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }
}
