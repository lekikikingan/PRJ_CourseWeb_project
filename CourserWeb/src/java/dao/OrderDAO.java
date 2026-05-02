package dao;

import dto.Order;
import utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderDAO {
    Connection con;

     public OrderDAO() {
    }

     public OrderDAO(Connection con) {
        this.con = con;
    }

    // Hàm nhận vào object Order, thực hiện Insert và trả về con số OrderID vừa tạo
    public int insertOrder(Order order) {
        int newOrderId = 0; // Mặc định là 0. Nếu cuối cùng vẫn là 0 nghĩa là Insert thất bại.

        // Bước 1: Câu lệnh SQL (Tuyệt đối KHÔNG liệt kê cột OrderID vào đây)
        String sql = "INSERT INTO Orders (UserID, TotalAmount,Currency, Status, CreatedAt) VALUES (?, ?, ?,?, GETDATE())";

        try (Connection conn = DBUtils.getConnection();
             // Bước 2: BÍ QUYẾT LÀ ĐÂY! Báo cho JDBC biết tao muốn lấy lại cái Key vừa tự sinh ra
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Truyền dữ liệu vào các dấu ?
            ps.setInt(1, order.getUserID());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, order.getCurrency());
            ps.setString(4, order.getStatus());

            // Bước 3: Bóp cò! Thực thi lệnh Insert xuống DB
            int affectedRows = ps.executeUpdate();

            // Bước 4: Kiểm tra xem có thực sự Insert thành công không
            if (affectedRows > 0) {
                // Bước 5: "Hứng" cái ID vừa sinh ra
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    // Di chuyển con trỏ đọc dữ liệu
                    if (rs.next()) {
                        // Lấy giá trị ở cột đầu tiên (chính là cái OrderID) gán vào biến
                        newOrderId = rs.getInt(1);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return newOrderId;
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        String sql = "UPDATE Orders SET Status = ? WHERE OrderID = ?";
        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public int insertOrder(int userID, double totalAmount){
        String sql = "INSERT INTO Orders (UserID, TotalAmount, Currency, Status, CreatedAt) VALUES (?, ?, 'VND', 'Pending', GETDATE())";
        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, userID);
            ps.setDouble(2, totalAmount);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

}
