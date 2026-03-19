package dao;

import dto.CourseRegistration;
import utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CourseRegistrationDAO {

    public ArrayList<CourseRegistration> getCourseRegistrationsByUserID(int userID) {
        ArrayList<CourseRegistration> list = new ArrayList<>();
        String sql =
                "  SELECT \n" +
                "    c.CourseID, \n" +
               "    o.OrderID, \n" +
                "    c.Title, \n" +
                "    c.ThumbnailURL, \n" +
                "    o.CreatedAt, \n" +
                "    o.Status,\n" +
                "    od.PriceAtPurchase -- (Nếu em muốn hiển thị giá tiền lúc mua)\n" +
                "FROM Orders o\n" +
                "INNER JOIN OrderDetails od ON o.OrderID = od.OrderID\n" +
                "INNER JOIN Courses c ON od.CourseID = c.CourseID\n" +
                "WHERE o.UserID = ? -- Lấy giá trị UserID từ Session truyền vào dấu ? này\n" +
                "ORDER BY o.CreatedAt DESC;";

        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, userID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CourseRegistration registration = new CourseRegistration(
                        rs.getInt("CourseID"),
                        rs.getInt("OrderID"),
                        rs.getString("Title"),
                        rs.getString("ThumbnailURL"),
                        rs.getString("CreatedAt"),
                        rs.getString("Status"),
                        rs.getDouble("PriceAtPurchase")
                );
                list.add(registration);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    }

