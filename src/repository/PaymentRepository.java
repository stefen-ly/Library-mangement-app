package src.repository;

import src.model.finance.Fine;
import src.model.finance.Payment;
import java.util.List;

public interface PaymentRepository {
    void saveFine(Fine fine);
    Fine findFineById(String fineId);
    List<Fine> findAllFines();
    List<Fine> findByMemberId(String memberId);
    void updateFine(Fine fine);
    
    void savePayment(Payment payment);
    Payment findPaymentById(String paymentId);
    List<Payment> findAllPayments();
    List<Payment> findPaymentsByMemberId(String memberId);
    void updatePayment(Payment payment);
}
