/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Course;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import utils.DBUtils;

/**
 *
 * @author Windows
 */
public class CourseListDAO {

    public List<Course> getAllCourses()  {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT [CourseID]\n" +
                "      ,[InstructorID]\n" +
                "      ,[CategoryID]\n" +
                "      ,[Title]\n" +
                "      ,[Description]\n" +
                "      ,[Price]\n" +
                "      ,[ThumbnailURL]\n" +
                "      ,[Status]\n" +
                "      ,[CreatedAt]\n" +
                "      ,[UpdatedAt]\n" +
                "  FROM [CourseWebDB].[dbo].[Courses]" +
                " WHERE Status = 'OPEN'";

        try ( Connection cn = DBUtils.getConnection();  PreparedStatement ps = cn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course course = new Course(
                        rs.getString("CourseID"),
                        rs.getString("InstructorID"),
                        rs.getString("CategoryID"),
                        rs.getString("Title"),
                        rs.getString("Description"),
                        rs.getDouble("Price"),
                        rs.getDate("CreatedAt"),
                        rs.getDate("UpdatedAt"),
                        rs.getString("Status"),
                        rs.getString("ThumbnailURL")
                );
                list.add(course);
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error in getAllCourses: " + e.getMessage());
        }
        return list;
    }

    public Course getCourseByID(String courseID) {
        Course course = null;
        String sql = "SELECT [CourseID]\n" +
                "      ,[InstructorID]\n" +
                "      ,[CategoryID]\n" +
                "      ,[Title]\n" +
                "      ,[Description]\n" +
                "      ,[Price]\n" +
                "      ,[ThumbnailURL]\n" +
                "      ,[Status]\n" +
                "      ,[CreatedAt]\n" +
                "      ,[UpdatedAt]\n" +
                "  FROM [CourseWebDB].[dbo].[Courses]" +
                " WHERE CourseID = ?";

        try ( Connection cn = DBUtils.getConnection();  PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, courseID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                course = new Course(
                        rs.getString("CourseID"),
                        rs.getString("InstructorID"),
                        rs.getString("CategoryID"),
                        rs.getString("Title"),
                        rs.getString("Description"),
                        rs.getDouble("Price"),
                        rs.getDate("CreatedAt"),
                        rs.getDate("UpdatedAt"),
                        rs.getString("Status"),
                        rs.getString("ThumbnailURL")
                );
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error in getCourseByID: " + e.getMessage());
        }
        return course;
    }


}
