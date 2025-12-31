package src.service;

import src.model.finance.Fine;
import src.model.finance.Payment;
import java.util.List;

public interface PaymentService {
    Fine createFine(String transactionId, String memberId, double amount, String reason);
    Payment processPayment(String fineId, String memberId, double amount, String paymentMethod);
    List<Fine> getMemberFines(String memberId);
    List<Payment> getMemberPayments(String memberId);
    double getTotalOutstandingFine(String memberId);
}
