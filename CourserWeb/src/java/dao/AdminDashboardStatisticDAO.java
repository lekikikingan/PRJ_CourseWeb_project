package dao;

import dto.CourseRegistration;
import dto.CourseStastistic;
import utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AdminDashboardStatisticDAO {
    public int getTotalUsers() {
        String sql = "SELECT COUNT(*) FROM Users";
        int totalUsers = 0;
        try(Connection conn = DBUtils.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){
           ResultSet result = ps.executeQuery();
             // Lấy giá trị tổng số người dùng từ ResultSet, nếu dừng ở getResultSet thì chỉ là chạy câu lệnh, chưa lấy được kết quả, phải gọi getInt(1) để lấy giá trị từ cột đầu tiên của ResultSet
            if(result.next())
                totalUsers = result.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }
        return totalUsers;
    }

    public int getTotalCourses() {
        String sql = "SELECT COUNT(*) FROM Courses";
        int totalCourses = 0;
        try(Connection conn = DBUtils.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){
            ResultSet result = ps.executeQuery();
            // Lấy giá trị tổng số người dùng từ ResultSet, nếu dừng ở getResultSet thì chỉ là chạy câu lệnh, chưa lấy được kết quả, phải gọi getInt(1) để lấy giá trị từ cột đầu tiên của ResultSet
            if(result.next())
                totalCourses = result.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }
        return totalCourses;
    }

    public ArrayList<CourseStastistic>  getTotalUsersPerCourse() throws SQLException, ClassNotFoundException {
        ArrayList<CourseStastistic> list = new ArrayList<>();
        String sql = "SELECT c.Title, COUNT(e.UserID) AS TotalUsers\n" +
                "FROM Courses c\n" +
                "LEFT JOIN Enrollments e ON c.CourseID = e.CourseID\n" +
                "GROUP BY c.CourseID, c.Title\n";
        int totalUsersPerCourse = 0;
        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);) {
            ResultSet result = ps.executeQuery();
            // Lấy giá trị tổng số người dùng từ ResultSet, nếu dừng ở getResultSet thì chỉ là chạy câu lệnh, chưa lấy được kết quả, phải gọi getInt(1) để lấy giá trị từ cột đầu tiên của ResultSet
            CourseRegistration courseStastistic = new CourseRegistration();
            while(result.next()){
                String courseTitle = result.getString("Title");
                int totalUsers = result.getInt("TotalUsers");
                list.add(new CourseStastistic(courseTitle, totalUsers));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

}
