package dao;

import dto.Order;
import dto.OrderDetail;
import utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderDetailDAO {
    Connection con;

    public OrderDetailDAO(Connection conn) {
    }
    public OrderDetailDAO() {
    }

    public boolean addOrderDetail(OrderDetail orderDetail) {
        String sql = "INSERT INTO OrderDetails (OrderID, CourseID, PriceAtPurchase) VALUES (?, ?, ?)";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, orderDetail.getOrderID());
            ps.setInt(2, orderDetail.getCourseID());
            ps.setDouble(3, orderDetail.getPriceAtPurchase());
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addOrderDetail(int orderID, int courseID, double priceAtPurchase) {
        String sql = "INSERT INTO OrderDetails (OrderID, CourseID, PriceAtPurchase) VALUES (?, ?, ?)";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, orderID);
            ps.setInt(2, courseID);
            ps.setDouble(3, priceAtPurchase);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }


}
