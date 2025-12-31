package src.model.borrowing;

import java.io.Serializable;

public class ReturnRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String returnId;
    private String transactionId;
    private String returnDate;
    private String bookCondition;
    private boolean damageCharge;
    private String notes;
    
    public ReturnRecord(String returnId, String transactionId, String returnDate) {
        this.returnId = returnId;
        this.transactionId = transactionId;
        this.returnDate = returnDate;
        this.damageCharge = false;
    }
    
    // Getters and Setters
    public String getReturnId() { return returnId; }
    
    public String getTransactionId() { return transactionId; }
    
    public String getReturnDate() { return returnDate; }
    
    public String getBookCondition() { return bookCondition; }
    public void setBookCondition(String bookCondition) { this.bookCondition = bookCondition; }
    
    public boolean isDamageCharge() { return damageCharge; }
    public void setDamageCharge(boolean damageCharge) { this.damageCharge = damageCharge; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    @Override
    public String toString() {
        return "ReturnRecord{" +
                "returnId='" + returnId + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", bookCondition='" + bookCondition + '\'' +
                ", damageCharge=" + damageCharge +
                '}';
    }
}
