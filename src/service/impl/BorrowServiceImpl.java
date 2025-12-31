package src.service.impl;

import src.model.borrowing.BorrowTransaction;
import src.repository.BorrowRepository;
import src.service.BorrowService;
import src.util.DateUtil;
import src.util.IdGenerator;
import java.time.LocalDate;
import java.util.List;

public class BorrowServiceImpl implements BorrowService {
    private BorrowRepository borrowRepository;
    
    public BorrowServiceImpl(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }
    
    @Override
    public BorrowTransaction borrowBook(String memberId, String copyId, int borrowDays) {
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(borrowDays);
        
        BorrowTransaction transaction = new BorrowTransaction(
                IdGenerator.generateTransactionId(),
                memberId,
                copyId,
                borrowDate.toString(),
                dueDate.toString()
        );
        
        borrowRepository.saveBorrow(transaction);
        return transaction;
    }
    
    @Override
    public List<BorrowTransaction> getMemberBorrows(String memberId) {
        return borrowRepository.findByMemberId(memberId);
    }
    
    @Override
    public List<BorrowTransaction> getActiveBorrows() {
        return borrowRepository.findActiveBorrows();
    }
    
    @Override
    public double calculateOverdueFine(String transactionId) {
        BorrowTransaction transaction = borrowRepository.findBorrowById(transactionId);
        if (transaction == null || !"ACTIVE".equals(transaction.getStatus())) {
            return 0;
        }
        
        LocalDate dueDate = LocalDate.parse(transaction.getDueDate());
        LocalDate today = LocalDate.now();
        
        if (today.isAfter(dueDate)) {
            long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(dueDate, today);
            return overdueDays * 5.0;  // 5 per day fine
        }
        return 0;
    }
    
    @Override
    public BorrowTransaction getBorrowDetails(String transactionId) {
        return borrowRepository.findBorrowById(transactionId);
    }
}
