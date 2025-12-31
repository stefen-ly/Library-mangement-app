package src.service;

import src.model.book.Book;
import src.model.book.BookCopy;
import src.model.borrowing.BorrowTransaction;
import src.model.user.Member;
import java.util.List;

public interface BorrowService {
    BorrowTransaction borrowBook(String memberId, String copyId, int borrowDays);
    List<BorrowTransaction> getMemberBorrows(String memberId);
    List<BorrowTransaction> getActiveBorrows();
    double calculateOverdueFine(String transactionId);
    BorrowTransaction getBorrowDetails(String transactionId);
}
