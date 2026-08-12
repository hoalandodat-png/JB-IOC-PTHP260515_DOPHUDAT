CREATE DATABASE db_library__managementt;
-- 1. Tạo bảng borrow_cards
CREATE TABLE IF NOT EXISTS borrow_cards (
                                            card_id         SERIAL          PRIMARY KEY,
                                            book_title      VARCHAR(150)    NOT NULL,
                                            borrower_name   VARCHAR(100)    NOT NULL,
                                            borrow_date     TIMESTAMP       NOT NULL,
                                            return_deadline  TIMESTAMP       NOT NULL,
                                            quantity        INT             NOT NULL,
                                            status          VARCHAR(30)     NOT NULL
);
-- Thêm dữ liệu mẫu
INSERT INTO borrow_cards (book_title, borrower_name, borrow_date, return_deadline, quantity, status) VALUES
                                                                                                         ('Lập trình Java cơ bản', 'Nguyễn Văn A', '2026-08-01 08:00:00', '2026-08-15 08:00:00', 2, 'Borrowing'),
                                                                                                         ('Cơ sở dữ liệu', 'Trần Thị B', '2026-07-20 10:00:00', '2026-08-03 10:00:00', 1, 'Returned'),
                                                                                                         ('Cấu trúc dữ liệu và giải thuật', 'Lê Văn C', '2026-07-10 09:00:00', '2026-07-24 09:00:00', 3, 'Overdue'),
                                                                                                         ('Mạng máy tính', 'Nguyễn Văn A', '2026-08-05 14:00:00', '2026-08-19 14:00:00', 1, 'Borrowing'),
                                                                                                         ('Lập trình Web với Java', 'Phạm Thị D', '2026-08-10 11:00:00', '2026-08-24 11:00:00', 2, 'Borrowing');

-- ============================================
-- 2. Tạo các Functions và Stored Procedures
-- ============================================

-- Function 1: Lấy danh sách tất cả phiếu mượn
CREATE OR REPLACE FUNCTION fn_get_all_borrow_cards()
    RETURNS TABLE (
                      o_card_id INT,
                      o_book_title VARCHAR(150),
                      o_borrower_name VARCHAR(100),
                      o_borrow_date TIMESTAMP,
                      o_return_deadline TIMESTAMP,
                      o_quantity INT,
                      o_status VARCHAR(30)
                  )
    LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
        SELECT card_id, book_title, borrower_name, borrow_date, return_deadline, quantity, status
        FROM borrow_cards
        ORDER BY card_id;
END;
$$;

-- Procedure 2: Thêm mới một phiếu mượn
CREATE OR REPLACE PROCEDURE sp_add_borrow_card(
    p_book_title VARCHAR(150),
    p_borrower_name VARCHAR(100),
    p_borrow_date TIMESTAMP,
    p_return_deadline TIMESTAMP,
    p_quantity INT,
    p_status VARCHAR(30)
)
    LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO borrow_cards (book_title, borrower_name, borrow_date, return_deadline, quantity, status)
    VALUES (p_book_title, p_borrower_name, p_borrow_date, p_return_deadline, p_quantity, p_status);
END;
$$;

-- Function 3: Lấy danh sách phiếu mượn theo tên độc giả (borrower_name)
CREATE OR REPLACE FUNCTION fn_get_borrow_cards_by_borrower(p_borrower_name VARCHAR)
    RETURNS TABLE (
                      o_card_id INT,
                      o_book_title VARCHAR(150),
                      o_borrower_name VARCHAR(100),
                      o_borrow_date TIMESTAMP,
                      o_return_deadline TIMESTAMP,
                      o_quantity INT,
                      o_status VARCHAR(30)
                  )
    LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
        SELECT card_id, book_title, borrower_name, borrow_date, return_deadline, quantity, status
        FROM borrow_cards
        WHERE LOWER(borrower_name) LIKE LOWER('%' || p_borrower_name || '%')
        ORDER BY card_id;
END;
$$;

-- Procedure 4: Cập nhật thông tin phiếu mượn theo card_id
CREATE OR REPLACE PROCEDURE sp_update_borrow_card(
    p_card_id INT,
    p_book_title VARCHAR(150),
    p_borrower_name VARCHAR(100),
    p_borrow_date TIMESTAMP,
    p_return_deadline TIMESTAMP,
    p_quantity INT,
    p_status VARCHAR(30)
)
    LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE borrow_cards
    SET book_title = p_book_title,
        borrower_name = p_borrower_name,
        borrow_date = p_borrow_date,
        return_deadline = p_return_deadline,
        quantity = p_quantity,
        status = p_status
    WHERE card_id = p_card_id;
END;
$$;

-- Procedure 5: Xóa phiếu mượn theo card_id
CREATE OR REPLACE PROCEDURE sp_delete_borrow_card(p_card_id INT)
    LANGUAGE plpgsql
AS $$
BEGIN
    DELETE FROM borrow_cards WHERE card_id = p_card_id;
END;
$$;

-- Function 6: Tìm kiếm phiếu mượn theo tên sách (tìm gần đúng, không phân biệt hoa thường)
CREATE OR REPLACE FUNCTION fn_search_borrow_cards_by_book_title(p_book_title VARCHAR)
    RETURNS TABLE (
                      o_card_id INT,
                      o_book_title VARCHAR(150),
                      o_borrower_name VARCHAR(100),
                      o_borrow_date TIMESTAMP,
                      o_return_deadline TIMESTAMP,
                      o_quantity INT,
                      o_status VARCHAR(30)
                  )
    LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
        SELECT card_id, book_title, borrower_name, borrow_date, return_deadline, quantity, status
        FROM borrow_cards
        WHERE LOWER(book_title) LIKE LOWER('%' || p_book_title || '%')
        ORDER BY card_id;
END;
$$;
