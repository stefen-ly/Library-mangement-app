package src.service.impl;

import src.model.borrowing.BorrowTransaction;
import src.model.borrowing.ReturnRecord;
import src.repository.BorrowRepository;
import src.service.BorrowService;
import src.service.ReturnService;
import src.util.IdGenerator;
import java.time.LocalDate;

public class ReturnServiceImpl implements ReturnService {
    private BorrowRepository borrowRepository;
    private BorrowService borrowService;
    
    public ReturnServiceImpl(BorrowRepository borrowRepository, BorrowService borrowService) {
        this.borrowRepository = borrowRepository;
        this.borrowService = borrowService;
    }
    
    @Override
    public ReturnRecord returnBook(String transactionId, String bookCondition) {
        BorrowTransaction transaction = borrowRepository.findBorrowById(transactionId);
        if (transaction == null) {
            return null;
        }
        
        transaction.setReturnDate(LocalDate.now().toString());
        transaction.setStatus("RETURNED");
        borrowRepository.updateBorrow(transaction);
        
        ReturnRecord record = new ReturnRecord(
                IdGenerator.generateReturnId(),
                transactionId,
                LocalDate.now().toString()
        );
        record.setBookCondition(bookCondition);
        
        return record;
    }
    
    @Override
    public double calculateFine(String transactionId) {
        return borrowService.calculateOverdueFine(transactionId);
    }
    
    @Override
    public void processReturn(String transactionId, String condition) {
        returnBook(transactionId, condition);
    }
    
    @Override
    public ReturnRecord getReturnRecord(String returnId) {
        return null;
    }
}
