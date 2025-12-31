package src.model.borrowing;

import java.io.Serializable;

public class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String reservationId;
    private String memberId;
    private String isbn;
    private String reservationDate;
    private String expiryDate;
    private String status;
    
    public Reservation(String reservationId, String memberId, String isbn, 
                      String reservationDate, String expiryDate) {
        this.reservationId = reservationId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.reservationDate = reservationDate;
        this.expiryDate = expiryDate;
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public String getReservationId() { return reservationId; }
    
    public String getMemberId() { return memberId; }
    
    public String getIsbn() { return isbn; }
    
    public String getReservationDate() { return reservationDate; }
    
    public String getExpiryDate() { return expiryDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
