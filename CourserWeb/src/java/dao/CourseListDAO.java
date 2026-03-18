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
 * This class is responsible for handling database operations related to courses, such as retrieving course information from the database.
 * It provides methods to get all courses and to get a specific course by its ID
 * @author Windows
 */
public class CourseListDAO {

    /**
     * This method retrieves all courses from the database that have a status of "OPEN".
     * @return a list of Course objects representing the open courses in the database. If there are no open courses, it returns an empty list.
     * If there is an error during database access, it also returns an empty list and prints an error message to the console.
     */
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
                        rs.getInt("CourseID"),
                        rs.getInt("InstructorID"),
                        rs.getInt("CategoryID"),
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


    /**
     * This method retrieves all courses from the database that include all statuses
     *
     * @return a list of Course objects representing all courses in the database.
     */

    public List<Course> getAllCoursesByAdmin()  {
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
                "  FROM [CourseWebDB].[dbo].[Courses]";

        try ( Connection cn = DBUtils.getConnection();  PreparedStatement ps = cn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course course = new Course(
                        rs.getInt("CourseID"),
                        rs.getInt("InstructorID"),
                        rs.getInt("CategoryID"),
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
    /**
     * this course retrieves a specific course from the database based on the provided course ID.
     * It executes a SQL query to find the course with the matching ID and returns a Course object if found.
     * If no course is found with the given ID, it returns null.
     * If there is an error during database access, it also returns null and prints an error message to the console.
     * @param courseID
     * @return Course object
     */
    public Course getCourseByID(int courseID) {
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
            ps.setInt(1, courseID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                course = new Course(
                        rs.getInt("CourseID"),
                        rs.getInt("InstructorID"),
                        rs.getInt("CategoryID"),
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

    public boolean addCourse(Course course) throws Exception {

        String sql = "INSERT INTO Courses (InstructorID, CategoryID, Title, Description, Price, ThumbnailURL, Status, CreatedAt) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, GETDATE())";

        try ( Connection con = DBUtils.getConnection();  PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, course.getInstructorID());
            ps.setInt(2, course.getCategoryID());
            ps.setString(3, course.getTitle());
            ps.setString(4, course.getDescription());
            ps.setDouble(5, course.getPrice());
            ps.setString(6, course.getThumbnailUrl());
            ps.setString(7, course.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateCourse(Course course) throws Exception {

        String sql = "UPDATE Courses "
                + "SET InstructorID=?, CategoryID=?, Title=?, Description=?, Price=?, ThumbnailURL=?, Status=?, UpdatedAt=GETDATE() "
                + "WHERE CourseID=?";

        try ( Connection con = DBUtils.getConnection();  PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, course.getInstructorID());
            ps.setInt(2, course.getCategoryID());
            ps.setString(3, course.getTitle());
            ps.setString(4, course.getDescription());
            ps.setDouble(5, course.getPrice());
            ps.setString(6, course.getThumbnailUrl());
            ps.setString(7, course.getStatus());
            ps.setInt(8, course.getCourseID());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteCourse(int courseID) throws Exception {

        String sql = "UPDATE Courses SET Status='INACTIVE' WHERE CourseID=?";

        try ( Connection con = DBUtils.getConnection();  PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseID);

            return ps.executeUpdate() > 0;
        }
    }
}
