package dao;

import dto.EnrolledCourse;
import dto.Enrollment;
import dto.User;
import utils.DBUtils;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * This class is responsible for handling database operations related to course enrollments, such as retrieving the list of courses a user is enrolled in.
 * It provides a method to get enrolled courses by user ID.
 * @author Kim Ngan
 */
public class EnrollmentDAO {
    /**
     * This method retrieves a list of courses that a user is enrolled in based on their user ID.
     * It performs a SQL query to join the Courses and Enrollments tables, filtering by the specified user ID.
     * @param userID
     * @return an ArrayList of EnrolledCourse objects representing the courses the user is enrolled in. If the user is not enrolled in any courses, it returns an empty list.
     */
    public ArrayList<EnrolledCourse> getEnrolledCoursesByUserID(Integer userID) {
        ArrayList<EnrolledCourse> enrolledList = new ArrayList<>();
        EnrolledCourse course = new EnrolledCourse();
        String sql = "  SELECT [EnrollmentID],[UserID], e.[CourseID],[EnrollmentDate],[ProgressPercent] ,[IsCompleted],\n" +
                "[CompletedAt], [InstructorID],[CategoryID] , [Title], [Description], [Price],[ThumbnailURL],[Status],\n" +
                "[CreatedAt], [UpdatedAt]\n" +
                "  FROM Courses as c JOIN Enrollments as e ON c.CourseID = e.CourseID\n" +
                "  WHERE UserID = ? AND c.Status = 'OPEN'";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(String.valueOf(userID)));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String enrollmentID = rs.getString("EnrollmentID");
                String courseID = rs.getString("CourseID");
                LocalDate enrollmentDate = rs.getObject("EnrollmentDate", LocalDate.class);
                String progressPercent = rs.getString("ProgressPercent");
                Boolean isCompleted = rs.getBoolean("IsCompleted");
                LocalDateTime completedAt = rs.getObject("CompletedAt", LocalDateTime.class);
                String instructorID = rs.getString("InstructorID");
                String categoryID = rs.getString("CategoryID");
                String title = rs.getString("Title");
                String description = rs.getString("Description");
                String price = rs.getString("Price");
                String thumbnailURL = rs.getString("ThumbnailURL");
                String status = rs.getString("Status");
                LocalDate createdAt = rs.getObject("CreatedAt", LocalDate.class);
                LocalDate updatedAt = rs.getObject("UpdatedAt", LocalDate.class);

                course = new EnrolledCourse(enrollmentID, String.valueOf(userID), courseID, enrollmentDate, Double.parseDouble(progressPercent), isCompleted, completedAt, instructorID, categoryID, title, description, Double.parseDouble(price), thumbnailURL, status, createdAt, updatedAt);

                enrolledList.add(course);
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error in getEnrolledCoursesByUserID: " + e.getMessage());
        }
        return enrolledList;
    }

    public boolean enrollInCourse(Enrollment enrollment) {
        String sql = "INSERT INTO [Enrollments]\n" +
                "           ([UserID]\n" +
                "           ,[CourseID]\n" +
                "           ,[EnrollmentDate]\n" +
                "           ,[ProgressPercent]\n" +
                "           ,[IsCompleted]\n" +
                "           ,[CompletedAt])\n" +
                "     VALUES\n" +
                "           (?,?,GETDATE(),0,0,NULL)";

            try(Connection cn = DBUtils.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)){

                ps.setInt(1, enrollment.getUserID());
                ps.setInt(2, enrollment.getCourseID());

                int result = ps.executeUpdate();
                return result > 0;
            }catch(SQLException | ClassNotFoundException e){
                System.out.println("Error in EnrollController: " + e.getMessage());
            }

            return false;
    }


    public boolean deleteEnrollment(int userId, int courseId) {
        String sql = "DELETE FROM Enrollments WHERE UserID = ? AND CourseID = ?";
        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, courseId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Hàm này trả về phần trăm tiến độ học tập. Trả về -1 nếu chưa từng đăng ký.
    public int getProgressPercent(int userId, int courseId) {
        int progress = -1;
        String sql = "SELECT ProgressPercent FROM Enrollments WHERE UserID = ? AND CourseID = ?";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, courseId);

            ResultSet rs = ps.executeQuery();
                if (rs.next())
                    progress = rs.getInt("ProgressPercent");


        } catch (Exception e) {
            e.printStackTrace();
        }
        return progress;
    }

}
