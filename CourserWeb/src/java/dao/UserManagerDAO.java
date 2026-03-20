/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.naming.spi.DirStateFactory;
import utils.DBUtils;

/**
 * This class is responsible for managing user-related database operations,
 * such as retrieving user information, adding new users, updating existing users, and deleting users.
 * It provides methods to perform these operations on the Users table in the database.
 * @author Windows
 */
public class UserManagerDAO {

    /**
     * This method retrieves all users from the database and returns them as a list of User objects.
     *
     * @return a list of User objects representing all users in the database. If there are no users, it returns an empty list.
     */
    public List<User> getAllUser() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM Users";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                User user = new User(
                        rs.getInt("UserID"),
                        rs.getString("Email"),
                        rs.getString("PasswordHash"),
                        rs.getInt("RoleID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("PhoneNumber"),
                        rs.getString("AvatarUrl"),
                        rs.getBoolean("IsEmailVerified"),
                        rs.getBoolean("IsActive"),
                        rs.getObject("CreatedAt", java.time.LocalDateTime.class),
                        rs.getObject("LastLogin", java.time.LocalDateTime.class),
                        rs.getObject("DayOfBirth", java.time.LocalDate.class),
                        rs.getString("VerificationToken")
                );
                list.add(user);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;

    }

    /**
     * This method retrieves a user from the database based on their unique ID
     *
     * @param id
     * @return a User object representing the user with the specified ID. If no user is found with the given ID, it returns null.
     */
    public User getUserByID(int id) {
        User user = null;
        String sql = "SELECT * FROM Users WHERE UserID=?";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User(
                        rs.getInt("UserID"),
                        rs.getString("Email"),
                        rs.getString("PasswordHash"),
                        rs.getInt("RoleID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("PhoneNumber"),
                        rs.getString("AvatarUrl"),
                        rs.getBoolean("IsEmailVerified"),
                        rs.getBoolean("IsActive"),
                        rs.getObject("CreatedAt", java.time.LocalDateTime.class),
                        rs.getObject("LastLogin", java.time.LocalDateTime.class),
                        rs.getObject("DayOfBirth", java.time.LocalDate.class),
                        rs.getString("VerificationToken")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    /**
     * This method adds a new user to the database by inserting their information into the Users table.
     *
     * @param user
     */
    public boolean addUser(User user) {
        int result = 0;
        String sql = "INSERT INTO Users(RoleID,Email,PhoneNumber,PasswordHash,FirstName,LastName, DayOfBirth, IsActive) VALUES(?,?,?,?,?,?,?,1)";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareCall(sql)) {
            ps.setInt(1, user.getRoleID());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhoneNumber());
            ps.setString(4, user.getPasswordHash());
            ps.setString(5, user.getFirstName());
            ps.setString(6, user.getLastName());
            ps.setDate(7, java.sql.Date.valueOf(java.time.LocalDate.now()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result > 0;
    }

    /**
     * This method updates the information of an existing user in the database based on their unique ID.
     * It modifies the user's role, email, phone number, first name, last name, and active status.
     *
     * @param user
     */
    public boolean updateUser(User user) {
        String sql = "UPDATE Users SET RoleID=?, Email=?, PhoneNumber=?, FirstName=?, LastName=?, IsActive=? WHERE UserID=?";
        int result = 0;
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, user.getRoleID());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhoneNumber());
            ps.setString(4, user.getFirstName());
            ps.setString(5, user.getLastName());
            ps.setBoolean(6, user.getActive());
            ps.setInt(7, user.getUserId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result > 0;
    }

    /**
     * This method deletes a user from the database by setting their active status to false (IsActive=0) based on their unique ID.
     *
     * @param id
     */
    public boolean deleteUser(int id) {
        String sql = "UPDATE Users SET IsActive=0 WHERE UserID=?";
        int result = 0;
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result > 0;
    }

    public boolean updateProfile(User newUser) {
        String sql = "UPDATE Users SET Email=?, PhoneNumber=?, PasswordHash=?, FirstName=?, LastName=?, DayOfBirth=?, AvatarUrl=? WHERE UserID=?";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, newUser.getEmail());
            ps.setString(2, newUser.getPhoneNumber());
            ps.setString(3, newUser.getPasswordHash());
            ps.setString(4, newUser.getFirstName());
            ps.setString(5, newUser.getLastName());
            ps.setDate(6, java.sql.Date.valueOf(newUser.getDateOfBirth()));
            ps.setString(7, newUser.getAvatarUrl());
            ps.setInt(8, newUser.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
