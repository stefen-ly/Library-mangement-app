package src.controller;

import src.model.finance.Fine;
import src.model.finance.Payment;
import src.repository.impl.PaymentRepositoryImpl;
import src.service.impl.PaymentServiceImpl;
import java.util.List;

public class PaymentController {
    private PaymentServiceImpl paymentService;
    
    public PaymentController() {
        this.paymentService = new PaymentServiceImpl(new PaymentRepositoryImpl());
    }
    
    public String createFine(String transactionId, String memberId, double amount, String reason) {
        try {
            Fine fine = paymentService.createFine(transactionId, memberId, amount, reason);
            return "Fine created successfully. Fine ID: " + fine.getFineId();
        } catch (Exception e) {
            return "Error creating fine: " + e.getMessage();
        }
    }
    
    public String processPayment(String fineId, String memberId, double amount, String paymentMethod) {
        try {
            Payment payment = paymentService.processPayment(fineId, memberId, amount, paymentMethod);
            return "Payment processed successfully. Payment ID: " + payment.getPaymentId();
        } catch (Exception e) {
            return "Error processing payment: " + e.getMessage();
        }
    }
    
    public List<Fine> getMemberFines(String memberId) {
        return paymentService.getMemberFines(memberId);
    }
    
    public List<Payment> getMemberPayments(String memberId) {
        return paymentService.getMemberPayments(memberId);
    }
    
    public double getTotalOutstandingFine(String memberId) {
        return paymentService.getTotalOutstandingFine(memberId);
    }
}
