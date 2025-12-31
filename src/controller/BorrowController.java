package src.controller;

import src.model.borrowing.BorrowTransaction;
import src.model.user.Member;
import src.repository.impl.BorrowRepositoryImpl;
import src.service.impl.BorrowServiceImpl;
import java.util.List;

public class BorrowController {
    private BorrowServiceImpl borrowService;
    
    public BorrowController() {
        this.borrowService = new BorrowServiceImpl(new BorrowRepositoryImpl());
    }
    
    public String borrowBook(String memberId, String copyId, int borrowDays) {
        try {
            BorrowTransaction transaction = borrowService.borrowBook(memberId, copyId, borrowDays);
            return "Book borrowed successfully. Transaction ID: " + transaction.getTransactionId();
        } catch (Exception e) {
            return "Error borrowing book: " + e.getMessage();
        }
    }
    
    public List<BorrowTransaction> getActiveBorrows() {
        return borrowService.getActiveBorrows();
    }
    
    public List<BorrowTransaction> getMemberBorrows(String memberId) {
        return borrowService.getMemberBorrows(memberId);
    }
    
    public double checkOverdueFine(String transactionId) {
        return borrowService.calculateOverdueFine(transactionId);
    }
    
    public BorrowTransaction getBorrowDetails(String transactionId) {
        return borrowService.getBorrowDetails(transactionId);
    }
}
