package dao;

import utils.DBUtils;

import java.sql.Connection;
import java.sql.SQLException;

public class CheckoutServiceDAO {
    public int processCheckout(int userId, int courseId, double price) throws SQLException {
        Connection conn = null;
        try {
            conn = DBUtils.getConnection();
            conn.setAutoCommit(false); // Bắt đầu Transaction ở tầng Service

            OrderDAO orderDao = new OrderDAO(conn);
            OrderDetailDAO detailDao = new OrderDetailDAO(conn);

            // 1.  OrderDAO chạy trước
            int newOrderId = orderDao.insertOrder(userId, price);

            // 2. lấy kết quả đưa cho OrderDetailDAO chạy tiếp
            detailDao.addOrderDetail(newOrderId, courseId, price);

            conn.commit();
            return newOrderId;

        } catch (Exception e) {
            if(conn != null) conn.rollback(); // 1 thằng lỗi, hủy cả 2
            return -1;
        }
    }
}
