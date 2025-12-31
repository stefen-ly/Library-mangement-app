package src.service;

import src.model.borrowing.BorrowTransaction;
import src.model.borrowing.ReturnRecord;

public interface ReturnService {
    ReturnRecord returnBook(String transactionId, String bookCondition);
    double calculateFine(String transactionId);
    void processReturn(String transactionId, String condition);
    ReturnRecord getReturnRecord(String returnId);
}
