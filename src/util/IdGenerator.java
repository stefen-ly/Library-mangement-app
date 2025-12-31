package src.util;

import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IdGenerator {
    private static int transactionCounter = 1000;
    private static int fineCounter = 5000;
    private static int paymentCounter = 10000;
    private static int reservationCounter = 3000;
    private static int returnCounter = 2000;
    
    /**
     * Generate transaction ID
     */
    public static synchronized String generateTransactionId() {
        return "TXN" + (++transactionCounter);
    }
    
    /**
     * Generate fine ID
     */
    public static synchronized String generateFineId() {
        return "FINE" + (++fineCounter);
    }
    
    /**
     * Generate payment ID
     */
    public static synchronized String generatePaymentId() {
        return "PAY" + (++paymentCounter);
    }
    
    /**
     * Generate reservation ID
     */
    public static synchronized String generateReservationId() {
        return "RES" + (++reservationCounter);
    }
    
    /**
     * Generate unique return ID
     */
    public static synchronized String generateReturnId() {
        return "RET" + (++returnCounter);
    }
    
    /**
     * Generate UUID
     */
    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }
    
    /**
     * Generate member ID
     */
    public static String generateMemberId() {
        return "MEM" + System.currentTimeMillis();
    }
    
    /**
     * Generate copy ID for books
     */
    public static String generateCopyId(String isbn) {
        return isbn + "-" + System.nanoTime();
    }
}
