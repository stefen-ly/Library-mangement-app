package src.repository;

import src.model.borrowing.BorrowTransaction;
import src.model.borrowing.Reservation;
import java.util.List;

public interface BorrowRepository {
    void saveBorrow(BorrowTransaction transaction);
    BorrowTransaction findBorrowById(String transactionId);
    List<BorrowTransaction> findAllBorrows();
    List<BorrowTransaction> findByMemberId(String memberId);
    List<BorrowTransaction> findActiveBorrows();
    void updateBorrow(BorrowTransaction transaction);
    
    void saveReservation(Reservation reservation);
    Reservation findReservationById(String reservationId);
    List<Reservation> findAllReservations();
    List<Reservation> findByMemberIdReservation(String memberId);
    void updateReservation(Reservation reservation);
}
