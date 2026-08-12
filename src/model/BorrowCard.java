package model;

import java.sql.Timestamp;

public class BorrowCard {
    private int cardId;
    private String bookTitle;
    private String borrowerName;
    private Timestamp borrowDate;
    private Timestamp returnDeadline;
    private int quantity;
    private String status;

    // Constructor không tham số
    public BorrowCard() {
    }

    // Constructor đầy đủ tham số
    public BorrowCard(int cardId, String bookTitle, String borrowerName,
                      Timestamp borrowDate, Timestamp returnDeadline, int quantity, String status) {
        this.cardId = cardId;
        this.bookTitle = bookTitle;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDeadline = returnDeadline;
        this.quantity = quantity;
        this.status = status;
    }

    // Constructor không có cardId (dùng khi thêm mới)
    public BorrowCard(String bookTitle, String borrowerName,
                      Timestamp borrowDate, Timestamp returnDeadline, int quantity, String status) {
        this.bookTitle = bookTitle;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDeadline = returnDeadline;
        this.quantity = quantity;
        this.status = status;
    }

    // Getter & Setter
    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public Timestamp getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Timestamp borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Timestamp getReturnDeadline() {
        return returnDeadline;
    }

    public void setReturnDeadline(Timestamp returnDeadline) {
        this.returnDeadline = returnDeadline;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("| %-8d | %-30s | %-20s | %-20s | %-20s | %-8d | %-12s |",
                cardId, bookTitle, borrowerName, borrowDate, returnDeadline, quantity, status);
    }
}
