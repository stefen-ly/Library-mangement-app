package src.controller;

import src.model.borrowing.Reservation;
import src.repository.impl.BorrowRepositoryImpl;
import src.service.impl.ReservationServiceImpl;
import java.util.List;

public class ReservationController {
    private ReservationServiceImpl reservationService;
    
    public ReservationController() {
        this.reservationService = new ReservationServiceImpl(new BorrowRepositoryImpl());
    }
    
    public String createReservation(String memberId, String isbn) {
        try {
            Reservation reservation = reservationService.createReservation(memberId, isbn);
            return "Reservation created successfully. Reservation ID: " + reservation.getReservationId();
        } catch (Exception e) {
            return "Error creating reservation: " + e.getMessage();
        }
    }
    
    public List<Reservation> getMemberReservations(String memberId) {
        return reservationService.getMemberReservations(memberId);
    }
    
    public List<Reservation> getBookReservations(String isbn) {
        return reservationService.getBookReservations(isbn);
    }
    
    public String cancelReservation(String reservationId) {
        try {
            reservationService.cancelReservation(reservationId);
            return "Reservation cancelled successfully.";
        } catch (Exception e) {
            return "Error cancelling reservation: " + e.getMessage();
        }
    }
    
    public String fulfillReservation(String reservationId) {
        try {
            reservationService.fulfillReservation(reservationId);
            return "Reservation fulfilled successfully.";
        } catch (Exception e) {
            return "Error fulfilling reservation: " + e.getMessage();
        }
    }
}
