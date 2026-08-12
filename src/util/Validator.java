package util;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Validator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Validate chuỗi không rỗng
    public static String inputNonEmptyString(Scanner scanner, String fieldName) {
        String input;
        while (true) {
            System.out.print("Nhập " + fieldName + ": ");
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println(">>> " + fieldName + " không được để trống! Vui lòng nhập lại.");
        }
    }

    // Validate số nguyên dương
    public static int inputPositiveInt(Scanner scanner, String fieldName) {
        while (true) {
            System.out.print("Nhập " + fieldName + ": ");
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println(">>> " + fieldName + " phải là số nguyên dương! Vui lòng nhập lại.");
            } catch (NumberFormatException e) {
                System.out.println(">>> " + fieldName + " phải là số nguyên! Vui lòng nhập lại.");
            }
        }
    }

    // Validate Timestamp (định dạng yyyy-MM-dd HH:mm:ss)
    public static Timestamp inputTimestamp(Scanner scanner, String fieldName) {
        while (true) {
            System.out.print("Nhập " + fieldName + " (yyyy-MM-dd HH:mm:ss): ");
            String input = scanner.nextLine().trim();
            try {
                LocalDateTime dateTime = LocalDateTime.parse(input, FORMATTER);
                return Timestamp.valueOf(dateTime);
            } catch (DateTimeParseException e) {
                System.out.println(">>> Định dạng ngày giờ không hợp lệ! Vui lòng nhập đúng định dạng (yyyy-MM-dd HH:mm:ss).");
            }
        }
    }

    // Validate trạng thái (Borrowing, Returned, Overdue)
    public static String inputStatus(Scanner scanner) {
        while (true) {
            System.out.print("Nhập trạng thái (Borrowing/Returned/Overdue): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Borrowing") ||
                input.equalsIgnoreCase("Returned") ||
                input.equalsIgnoreCase("Overdue")) {
                // Chuẩn hóa chữ cái đầu viết hoa
                return input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
            }
            System.out.println(">>> Trạng thái không hợp lệ! Chỉ được nhập: Borrowing, Returned hoặc Overdue.");
        }
    }

    // Validate card_id (số nguyên dương)
    public static int inputCardId(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã phiếu mượn (card_id): ");
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println(">>> Mã phiếu mượn phải là số nguyên dương! Vui lòng nhập lại.");
            } catch (NumberFormatException e) {
                System.out.println(">>> Mã phiếu mượn phải là số nguyên! Vui lòng nhập lại.");
            }
        }
    }

    // Validate xác nhận (y/n)
    public static boolean confirmAction(Scanner scanner, String message) {
        while (true) {
            System.out.print(message + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y")) {
                return true;
            } else if (input.equals("n")) {
                return false;
            }
            System.out.println(">>> Vui lòng nhập 'y' để xác nhận hoặc 'n' để hủy.");
        }
    }

    // Validate return_deadline phải sau borrow_date
    public static Timestamp inputReturnDeadline(Scanner scanner, Timestamp borrowDate) {
        while (true) {
            Timestamp returnDeadline = inputTimestamp(scanner, "hạn trả sách");
            if (returnDeadline.after(borrowDate)) {
                return returnDeadline;
            }
            System.out.println(">>> Hạn trả sách phải sau ngày mượn sách! Vui lòng nhập lại.");
        }
    }
}
