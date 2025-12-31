package src.service.impl;

import src.model.borrowing.Reservation;
import src.repository.BorrowRepository;
import src.service.ReservationService;
import src.util.IdGenerator;
import java.time.LocalDate;
import java.util.List;

public class ReservationServiceImpl implements ReservationService {
    private BorrowRepository borrowRepository;
    
    public ReservationServiceImpl(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }
    
    @Override
    public Reservation createReservation(String memberId, String isbn) {
        LocalDate reservationDate = LocalDate.now();
        LocalDate expiryDate = reservationDate.plusDays(7);  // 7 days validity
        
        Reservation reservation = new Reservation(
                IdGenerator.generateReservationId(),
                memberId,
                isbn,
                reservationDate.toString(),
                expiryDate.toString()
        );
        
        borrowRepository.saveReservation(reservation);
        return reservation;
    }
    
    @Override
    public List<Reservation> getMemberReservations(String memberId) {
        return borrowRepository.findByMemberIdReservation(memberId);
    }
    
    @Override
    public List<Reservation> getBookReservations(String isbn) {
        // filter by ISBN from all reservations
        List<Reservation> allReservations = borrowRepository.findAllReservations();
        return allReservations.stream()
                .filter(r -> r.getIsbn().equals(isbn))
                .collect(java.util.stream.Collectors.toList());
    }
    
    @Override
    public void cancelReservation(String reservationId) {
        Reservation reservation = borrowRepository.findReservationById(reservationId);
        if (reservation != null) {
            reservation.setStatus("CANCELLED");
            borrowRepository.updateReservation(reservation);
        }
    }
    
    @Override
    public void fulfillReservation(String reservationId) {
        Reservation reservation = borrowRepository.findReservationById(reservationId);
        if (reservation != null) {
            reservation.setStatus("FULFILLED");
            borrowRepository.updateReservation(reservation);
        }
    }
}
