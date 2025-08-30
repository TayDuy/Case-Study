package util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateTimeUtils {

    // Định dạng mặc định cho ngày giờ (dùng trong Invoice)
    private static final DateTimeFormatter dateTimeFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Định dạng mặc định cho ngày (dùng trong RevenueReport)
    private static final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // ===== LocalDateTime =====
    public static String formatDateTime(LocalDateTime dateTime) {
        return (dateTime != null) ? dateTime.format(dateTimeFormatter) : "";
    }

    public static LocalDateTime parseDateTime(String dateTimeStr) {
        try {
            return LocalDateTime.parse(dateTimeStr, dateTimeFormatter);
        } catch (DateTimeParseException e) {
            System.err.println("Date and time format error! Valid format: yyyy-MM-dd HH:mm:ss");
            return null;
        }
    }

    // ===== LocalDate =====
    public static String formatDate(LocalDate date) {
        return (date != null) ? date.format(dateFormatter) : "";
    }

    public static LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr, dateFormatter);
        } catch (DateTimeParseException e) {
            System.err.println("Date format error! Valid format: yyyy-MM-dd");
            return null;
        }
    }

    // ===== Lấy ngày giờ hiện tại =====
    public static String nowDateTimeString() {
        return formatDateTime(LocalDateTime.now());
    }

    public static String todayString() {
        return formatDate(LocalDate.now());
    }
}
