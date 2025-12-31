package src.service.impl;

import src.model.finance.Fine;
import src.model.finance.Payment;
import src.repository.PaymentRepository;
import src.service.PaymentService;
import src.util.IdGenerator;
import java.util.List;

public class PaymentServiceImpl implements PaymentService {
    private PaymentRepository paymentRepository;
    
    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }
    
    @Override
    public Fine createFine(String transactionId, String memberId, double amount, String reason) {
        Fine fine = new Fine(
                IdGenerator.generateFineId(),
                transactionId,
                memberId,
                amount,
                reason
        );
        paymentRepository.saveFine(fine);
        return fine;
    }
    
    @Override
    public Payment processPayment(String fineId, String memberId, double amount, String paymentMethod) {
        Fine fine = paymentRepository.findFineById(fineId);
        if (fine != null) {
            fine.setStatus("PAID");
            paymentRepository.updateFine(fine);
        }
        
        Payment payment = new Payment(
                IdGenerator.generatePaymentId(),
                fineId,
                memberId,
                amount,
                paymentMethod
        );
        paymentRepository.savePayment(payment);
        return payment;
    }
    
    @Override
    public List<Fine> getMemberFines(String memberId) {
        return paymentRepository.findByMemberId(memberId);
    }
    
    @Override
    public List<Payment> getMemberPayments(String memberId) {
        return paymentRepository.findPaymentsByMemberId(memberId);
    }
    
    @Override
    public double getTotalOutstandingFine(String memberId) {
        List<Fine> fines = paymentRepository.findByMemberId(memberId);
        return fines.stream()
                .filter(f -> "PENDING".equals(f.getStatus()))
                .mapToDouble(Fine::getAmount)
                .sum();
    }
}
