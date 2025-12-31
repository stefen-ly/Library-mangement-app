package src.repository.impl;

import src.model.borrowing.BorrowTransaction;
import src.model.borrowing.Reservation;
import src.repository.BorrowRepository;
import java.util.*;
import java.util.stream.Collectors;

public class BorrowRepositoryImpl implements BorrowRepository {
    private Map<String, BorrowTransaction> borrowTransactions = new HashMap<>();
    private Map<String, Reservation> reservations = new HashMap<>();
    
    @Override
    public void saveBorrow(BorrowTransaction transaction) {
        if (transaction != null) {
            borrowTransactions.put(transaction.getTransactionId(), transaction);
        }
    }
    
    @Override
    public BorrowTransaction findBorrowById(String transactionId) {
        return borrowTransactions.get(transactionId);
    }
    
    @Override
    public List<BorrowTransaction> findAllBorrows() {
        return new ArrayList<>(borrowTransactions.values());
    }
    
    @Override
    public List<BorrowTransaction> findByMemberId(String memberId) {
        return borrowTransactions.values().stream()
                .filter(t -> t.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<BorrowTransaction> findActiveBorrows() {
        return borrowTransactions.values().stream()
                .filter(t -> "ACTIVE".equals(t.getStatus()))
                .collect(Collectors.toList());
    }
    
    @Override
    public void updateBorrow(BorrowTransaction transaction) {
        if (transaction != null && borrowTransactions.containsKey(transaction.getTransactionId())) {
            borrowTransactions.put(transaction.getTransactionId(), transaction);
        }
    }
    
    @Override
    public void saveReservation(Reservation reservation) {
        if (reservation != null) {
            reservations.put(reservation.getReservationId(), reservation);
        }
    }
    
    @Override
    public Reservation findReservationById(String reservationId) {
        return reservations.get(reservationId);
    }
    
    @Override
    public List<Reservation> findAllReservations() {
        return new ArrayList<>(reservations.values());
    }
    
    @Override
    public List<Reservation> findByMemberIdReservation(String memberId) {
        return reservations.values().stream()
                .filter(r -> r.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }
    
    @Override
    public void updateReservation(Reservation reservation) {
        if (reservation != null && reservations.containsKey(reservation.getReservationId())) {
            reservations.put(reservation.getReservationId(), reservation);
        }
    }
}
