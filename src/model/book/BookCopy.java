package src.model.book;

import java.io.Serializable;

public class BookCopy implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String copyId;
    private String isbn;
    private String status;
    private String condition;
    private String locationShelf;
    
    public BookCopy(String copyId, String isbn) {
        this.copyId = copyId;
        this.isbn = isbn;
        this.status = "AVAILABLE";
        this.condition = "GOOD";
    }
    
    // Getters and Setters
    public String getCopyId() { return copyId; }
    
    public String getIsbn() { return isbn; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    
    public String getLocationShelf() { return locationShelf; }
    public void setLocationShelf(String locationShelf) { this.locationShelf = locationShelf; }
    
    @Override
    public String toString() {
        return "BookCopy{" +
                "copyId='" + copyId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", status='" + status + '\'' +
                ", condition='" + condition + '\'' +
                '}';
    }
}
