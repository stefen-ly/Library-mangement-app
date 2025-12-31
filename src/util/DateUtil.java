package src.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtil {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
    
    /**
     * current date
     */
    public static String getCurrentDate() {
        return LocalDate.now().toString();
    }
    
    /**
     * LocalDate
     */
    public static LocalDate parseDate(String dateString) {
        return LocalDate.parse(dateString, formatter);
    }
    
    /**
     * Format date from string
     */
    public static String formatDate(String dateString) {
        LocalDate date = parseDate(dateString);
        return date.toString();
    }
    
    /**
     * Calculate days between two dates
     */
    public static long daysBetween(String startDate, String endDate) {
        LocalDate start = parseDate(startDate);
        LocalDate end = parseDate(endDate);
        return ChronoUnit.DAYS.between(start, end);
    }
    
    /**
     * Check if date is overdue
     */
    public static boolean isOverdue(String dueDate) {
        LocalDate due = parseDate(dueDate);
        return LocalDate.now().isAfter(due);
    }
    
    /**
     * Add days to a date
     */
    public static String addDays(String dateString, int days) {
        LocalDate date = parseDate(dateString);
        return date.plusDays(days).toString();
    }
    
    /**
     * Subtract days from a date
     */
    public static String subtractDays(String dateString, int days) {
        LocalDate date = parseDate(dateString);
        return date.minusDays(days).toString();
    }
}
