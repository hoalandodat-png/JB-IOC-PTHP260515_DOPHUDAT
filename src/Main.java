import dao.BorrowCardDAO;
import model.BorrowCard;
import util.Validator;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final BorrowCardDAO borrowCardDAO = new BorrowCardDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = inputMenuChoice();

            switch (choice) {
                case 1:
                    showAllBorrowCards();
                    break;
                case 2:
                    addNewBorrowCard();
                    break;
                case 3:
                    updateBorrowCard();
                    break;
                case 4:
                    deleteBorrowCard();
                    break;
                case 5:
                    searchByBorrowerName();
                    break;
                case 6:
                    searchByBookTitle();
                    break;
                case 7:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println(">>> Lựa chọn không hợp lệ! Vui lòng chọn từ 1-7.");
            }
        } while (choice != 7);

        scanner.close();
    }

    // Hiển thị menu
    private static void printMenu() {
        System.out.println();
        System.out.println("=================== LIBRARY MANAGEMENT ===================");
        System.out.println("1. Danh sách tất cả phiếu mượn");
        System.out.println("2. Thêm mới phiếu mượn");
        System.out.println("3. Cập nhật thông tin phiếu mượn");
        System.out.println("4. Xóa phiếu mượn");
        System.out.println("5. Tìm kiếm phiếu mượn theo tên độc giả");
        System.out.println("6. Tìm kiếm phiếu mượn theo tên sách");
        System.out.println("7. Thoát");
        System.out.println("===========================================================");
    }

    // Nhập lựa chọn menu
    private static int inputMenuChoice() {
        System.out.print("Nhập lựa chọn của bạn: ");
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // 1. Hiển thị danh sách tất cả phiếu mượn
    private static void showAllBorrowCards() {
        System.out.println("\n===== DANH SÁCH TẤT CẢ PHIẾU MƯỢN =====");
        List<BorrowCard> list = borrowCardDAO.getAllBorrowCards();
        if (list.isEmpty()) {
            System.out.println("Không có phiếu mượn nào trong hệ thống.");
        } else {
            printTableHeader();
            for (BorrowCard card : list) {
                System.out.println(card.toString());
            }
            printTableFooter();
            System.out.println("Tổng số phiếu mượn: " + list.size());
        }
    }

    // 2. Thêm mới phiếu mượn
    private static void addNewBorrowCard() {
        System.out.println("\n===== THÊM MỚI PHIẾU MƯỢN =====");

        String bookTitle = Validator.inputNonEmptyString(scanner, "tên sách");
        String borrowerName = Validator.inputNonEmptyString(scanner, "tên độc giả");
        Timestamp borrowDate = Validator.inputTimestamp(scanner, "ngày mượn sách");
        Timestamp returnDeadline = Validator.inputReturnDeadline(scanner, borrowDate);
        int quantity = Validator.inputPositiveInt(scanner, "số lượng mượn");
        String status = Validator.inputStatus(scanner);

        BorrowCard card = new BorrowCard(bookTitle, borrowerName, borrowDate, returnDeadline, quantity, status);

        if (borrowCardDAO.addBorrowCard(card)) {
            System.out.println(">>> Thêm phiếu mượn thành công!");
        } else {
            System.out.println(">>> Thêm phiếu mượn thất bại!");
        }
    }

    // 3. Cập nhật phiếu mượn
    private static void updateBorrowCard() {
        System.out.println("\n===== CẬP NHẬT PHIẾU MƯỢN =====");

        int cardId = Validator.inputCardId(scanner);

        // Kiểm tra phiếu mượn có tồn tại không
        if (!borrowCardDAO.isCardExist(cardId)) {
            System.out.println(">>> Không tìm thấy phiếu mượn với mã: " + cardId);
            return;
        }

        System.out.println("Nhập thông tin mới cho phiếu mượn (card_id = " + cardId + "):");

        String bookTitle = Validator.inputNonEmptyString(scanner, "tên sách mới");
        String borrowerName = Validator.inputNonEmptyString(scanner, "tên độc giả mới");
        Timestamp borrowDate = Validator.inputTimestamp(scanner, "ngày mượn sách mới");
        Timestamp returnDeadline = Validator.inputReturnDeadline(scanner, borrowDate);
        int quantity = Validator.inputPositiveInt(scanner, "số lượng mượn mới");
        String status = Validator.inputStatus(scanner);

        BorrowCard card = new BorrowCard(cardId, bookTitle, borrowerName, borrowDate, returnDeadline, quantity, status);

        if (borrowCardDAO.updateBorrowCard(card)) {
            System.out.println(">>> Cập nhật phiếu mượn thành công!");
        } else {
            System.out.println(">>> Cập nhật phiếu mượn thất bại!");
        }
    }

    // 4. Xóa phiếu mượn
    private static void deleteBorrowCard() {
        System.out.println("\n===== XÓA PHIẾU MƯỢN =====");

        int cardId = Validator.inputCardId(scanner);

        // Kiểm tra phiếu mượn có tồn tại không
        if (!borrowCardDAO.isCardExist(cardId)) {
            System.out.println(">>> Không tìm thấy phiếu mượn với mã: " + cardId);
            return;
        }

        // Xác nhận trước khi xóa
        if (Validator.confirmAction(scanner, "Bạn có chắc chắn muốn xóa phiếu mượn có mã " + cardId + " không?")) {
            if (borrowCardDAO.deleteBorrowCard(cardId)) {
                System.out.println(">>> Xóa phiếu mượn thành công!");
            } else {
                System.out.println(">>> Xóa phiếu mượn thất bại!");
            }
        } else {
            System.out.println(">>> Đã hủy thao tác xóa.");
        }
    }

    // 5. Tìm kiếm phiếu mượn theo tên độc giả
    private static void searchByBorrowerName() {
        System.out.println("\n===== TÌM KIẾM PHIẾU MƯỢN THEO TÊN ĐỘC GIẢ =====");

        String borrowerName = Validator.inputNonEmptyString(scanner, "tên độc giả cần tìm");

        List<BorrowCard> list = borrowCardDAO.getBorrowCardsByBorrower(borrowerName);
        if (list.isEmpty()) {
            System.out.println("Không tìm thấy phiếu mượn nào với tên độc giả chứa: \"" + borrowerName + "\"");
        } else {
            System.out.println("Kết quả tìm kiếm (" + list.size() + " phiếu mượn):");
            printTableHeader();
            for (BorrowCard card : list) {
                System.out.println(card.toString());
            }
            printTableFooter();
        }
    }

    // 6. Tìm kiếm phiếu mượn theo tên sách
    private static void searchByBookTitle() {
        System.out.println("\n===== TÌM KIẾM PHIẾU MƯỢN THEO TÊN SÁCH =====");

        String bookTitle = Validator.inputNonEmptyString(scanner, "tên sách cần tìm");

        List<BorrowCard> list = borrowCardDAO.searchBorrowCardsByBookTitle(bookTitle);
        if (list.isEmpty()) {
            System.out.println("Không tìm thấy phiếu mượn nào với tên sách chứa: \"" + bookTitle + "\"");
        } else {
            System.out.println("Kết quả tìm kiếm (" + list.size() + " phiếu mượn):");
            printTableHeader();
            for (BorrowCard card : list) {
                System.out.println(card.toString());
            }
            printTableFooter();
        }
    }

    // In header bảng
    private static void printTableHeader() {
        System.out.println("+----------+--------------------------------+----------------------+----------------------+----------------------+----------+--------------+");
        System.out.printf("| %-8s | %-30s | %-20s | %-20s | %-20s | %-8s | %-12s |%n",
                "Card ID", "Tên sách", "Tên độc giả", "Ngày mượn", "Hạn trả", "SL", "Trạng thái");
        System.out.println("+----------+--------------------------------+----------------------+----------------------+----------------------+----------+--------------+");
    }

    // In footer bảng
    private static void printTableFooter() {
        System.out.println("+----------+--------------------------------+----------------------+----------------------+----------------------+----------+--------------+");
    }
}
