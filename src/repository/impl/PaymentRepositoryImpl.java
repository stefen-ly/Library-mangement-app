package src.repository.impl;

import src.model.finance.Fine;
import src.model.finance.Payment;
import src.repository.PaymentRepository;
import java.util.*;
import java.util.stream.Collectors;

public class PaymentRepositoryImpl implements PaymentRepository {
    private Map<String, Fine> fines = new HashMap<>();
    private Map<String, Payment> payments = new HashMap<>();
    
    @Override
    public void saveFine(Fine fine) {
        if (fine != null) {
            fines.put(fine.getFineId(), fine);
        }
    }
    
    @Override
    public Fine findFineById(String fineId) {
        return fines.get(fineId);
    }
    
    @Override
    public List<Fine> findAllFines() {
        return new ArrayList<>(fines.values());
    }
    
    @Override
    public List<Fine> findByMemberId(String memberId) {
        return fines.values().stream()
                .filter(f -> f.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }
    
    @Override
    public void updateFine(Fine fine) {
        if (fine != null && fines.containsKey(fine.getFineId())) {
            fines.put(fine.getFineId(), fine);
        }
    }
    
    @Override
    public void savePayment(Payment payment) {
        if (payment != null) {
            payments.put(payment.getPaymentId(), payment);
        }
    }
    
    @Override
    public Payment findPaymentById(String paymentId) {
        return payments.get(paymentId);
    }
    
    @Override
    public List<Payment> findAllPayments() {
        return new ArrayList<>(payments.values());
    }
    
    @Override
    public List<Payment> findPaymentsByMemberId(String memberId) {
        return payments.values().stream()
                .filter(p -> p.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }
    
    @Override
    public void updatePayment(Payment payment) {
        if (payment != null && payments.containsKey(payment.getPaymentId())) {
            payments.put(payment.getPaymentId(), payment);
        }
    }
}
