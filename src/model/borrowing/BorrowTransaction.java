package src.model.borrowing;

import java.io.Serializable;

public class BorrowTransaction implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String transactionId;
    private String memberId;
    private String copyId;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private String status;
    
    public BorrowTransaction(String transactionId, String memberId, String copyId, 
                            String borrowDate, String dueDate) {
        this.transactionId = transactionId;
        this.memberId = memberId;
        this.copyId = copyId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.status = "ACTIVE";
    }
    
    // Getters and Setters
    public String getTransactionId() { return transactionId; }
    
    public String getMemberId() { return memberId; }
    
    public String getCopyId() { return copyId; }
    
    public String getBorrowDate() { return borrowDate; }
    
    public String getDueDate() { return dueDate; }
    
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "BorrowTransaction{" +
                "transactionId='" + transactionId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", copyId='" + copyId + '\'' +
                ", borrowDate='" + borrowDate + '\'' +
                ", dueDate='" + dueDate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
