package src.service;

import src.model.borrowing.Reservation;
import java.util.List;

public interface ReservationService {
    Reservation createReservation(String memberId, String isbn);
    List<Reservation> getMemberReservations(String memberId);
    List<Reservation> getBookReservations(String isbn);
    void cancelReservation(String reservationId);
    void fulfillReservation(String reservationId);
}
