package src.controller;

import src.model.borrowing.ReturnRecord;
import src.repository.impl.BorrowRepositoryImpl;
import src.service.impl.BorrowServiceImpl;
import src.service.impl.ReturnServiceImpl;

public class ReturnController {
    private ReturnServiceImpl returnService;
    private BorrowServiceImpl borrowService;
    
    public ReturnController() {
        BorrowRepositoryImpl borrowRepository = new BorrowRepositoryImpl();
        this.borrowService = new BorrowServiceImpl(borrowRepository);
        this.returnService = new ReturnServiceImpl(borrowRepository, borrowService);
    }
    
    public String returnBook(String transactionId, String bookCondition) {
        try {
            ReturnRecord record = returnService.returnBook(transactionId, bookCondition);
            if (record != null) {
                double fine = returnService.calculateFine(transactionId);
                return "Book returned successfully. Return ID: " + record.getReturnId() + 
                       ". Fine Amount: $" + fine;
            } else {
                return "Transaction not found.";
            }
        } catch (Exception e) {
            return "Error returning book: " + e.getMessage();
        }
    }
    
    public double calculateFine(String transactionId) {
        return returnService.calculateFine(transactionId);
    }
    
    public void processReturn(String transactionId, String condition) {
        returnService.processReturn(transactionId, condition);
    }
}
