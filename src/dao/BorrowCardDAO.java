package dao;

import database.DatabaseConnection;
import model.BorrowCard;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowCardDAO {

    // 1. Lấy danh sách tất cả phiếu mượn - gọi Function fn_get_all_borrow_cards()
    public List<BorrowCard> getAllBorrowCards() {
        List<BorrowCard> list = new ArrayList<>();
        String sql = "SELECT * FROM fn_get_all_borrow_cards()";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BorrowCard card = new BorrowCard();
                card.setCardId(rs.getInt("o_card_id"));
                card.setBookTitle(rs.getString("o_book_title"));
                card.setBorrowerName(rs.getString("o_borrower_name"));
                card.setBorrowDate(rs.getTimestamp("o_borrow_date"));
                card.setReturnDeadline(rs.getTimestamp("o_return_deadline"));
                card.setQuantity(rs.getInt("o_quantity"));
                card.setStatus(rs.getString("o_status"));
                list.add(card);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách phiếu mượn: " + e.getMessage());
        }
        return list;
    }

    // 2. Thêm mới một phiếu mượn - gọi Procedure sp_add_borrow_card
    public boolean addBorrowCard(BorrowCard card) {
        String sql = "CALL sp_add_borrow_card(?::varchar, ?::varchar, ?::timestamp, ?::timestamp, ?::int, ?::varchar)";

        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setString(1, card.getBookTitle());
            cs.setString(2, card.getBorrowerName());
            cs.setTimestamp(3, card.getBorrowDate());
            cs.setTimestamp(4, card.getReturnDeadline());
            cs.setInt(5, card.getQuantity());
            cs.setString(6, card.getStatus());

            cs.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi khi thêm phiếu mượn: " + e.getMessage());
            return false;
        }
    }

    // 3. Lấy danh sách phiếu mượn theo tên độc giả - gọi Function fn_get_borrow_cards_by_borrower
    public List<BorrowCard> getBorrowCardsByBorrower(String borrowerName) {
        List<BorrowCard> list = new ArrayList<>();
        String sql = "SELECT * FROM fn_get_borrow_cards_by_borrower(?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, borrowerName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                BorrowCard card = new BorrowCard();
                card.setCardId(rs.getInt("o_card_id"));
                card.setBookTitle(rs.getString("o_book_title"));
                card.setBorrowerName(rs.getString("o_borrower_name"));
                card.setBorrowDate(rs.getTimestamp("o_borrow_date"));
                card.setReturnDeadline(rs.getTimestamp("o_return_deadline"));
                card.setQuantity(rs.getInt("o_quantity"));
                card.setStatus(rs.getString("o_status"));
                list.add(card);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm phiếu mượn theo tên độc giả: " + e.getMessage());
        }
        return list;
    }

    // 4. Cập nhật thông tin phiếu mượn theo card_id - gọi Procedure sp_update_borrow_card
    public boolean updateBorrowCard(BorrowCard card) {
        String sql = "CALL sp_add_borrow_card(?::varchar, ?::varchar, ?::timestamp, ?::timestamp, ?::int, ?::varchar)";

        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, card.getCardId());
            cs.setString(2, card.getBookTitle());
            cs.setString(3, card.getBorrowerName());
            cs.setTimestamp(4, card.getBorrowDate());
            cs.setTimestamp(5, card.getReturnDeadline());
            cs.setInt(6, card.getQuantity());
            cs.setString(7, card.getStatus());

            cs.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi khi cập nhật phiếu mượn: " + e.getMessage());
            return false;
        }
    }

    // 5. Xóa phiếu mượn theo card_id - gọi Procedure sp_delete_borrow_card
    public boolean deleteBorrowCard(int cardId) {
        String sql = "CALL sp_delete_borrow_card(?::int)";

        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, cardId);
            cs.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa phiếu mượn: " + e.getMessage());
            return false;
        }
    }

    // 6. Tìm kiếm phiếu mượn theo tên sách - gọi Function fn_search_borrow_cards_by_book_title
    public List<BorrowCard> searchBorrowCardsByBookTitle(String bookTitle) {
        List<BorrowCard> list = new ArrayList<>();
        String sql = "SELECT * FROM fn_search_borrow_cards_by_book_title(?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bookTitle);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                BorrowCard card = new BorrowCard();
                card.setCardId(rs.getInt("o_card_id"));
                card.setBookTitle(rs.getString("o_book_title"));
                card.setBorrowerName(rs.getString("o_borrower_name"));
                card.setBorrowDate(rs.getTimestamp("o_borrow_date"));
                card.setReturnDeadline(rs.getTimestamp("o_return_deadline"));
                card.setQuantity(rs.getInt("o_quantity"));
                card.setStatus(rs.getString("o_status"));
                list.add(card);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm phiếu mượn theo tên sách: " + e.getMessage());
        }
        return list;
    }

    // Kiểm tra phiếu mượn có tồn tại theo card_id
    public boolean isCardExist(int cardId) {
        String sql = "SELECT COUNT(*) FROM borrow_cards WHERE card_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cardId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi kiểm tra phiếu mượn: " + e.getMessage());
        }
        return false;
    }
}
