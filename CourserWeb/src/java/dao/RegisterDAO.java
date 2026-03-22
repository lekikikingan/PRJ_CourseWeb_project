package dao;

import dto.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utils.DBUtils;
import utils.Email;

public class RegisterDAO {

    public boolean insertRegister(User user) {
        String sql = "INSERT INTO Users([RoleID],[Email],[PhoneNumber], [PasswordHash],[FirstName], [LastName],[isEmailVerified], [VerificationToken]) "
                + "VALUES (?,?,?,?,?,?,?,?)";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql);) {

            // 1. Sửa INSERT TO -> INSERT INTO
            ps.setInt(1, user.getRoleID());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhoneNumber());
            ps.setString(4, user.getPasswordHash());
            ps.setString(5, user.getFirstName());
            ps.setString(6, user.getLastName());
            ps.setString(7, "0"); // Mặc định là 0, tức là chưa xác thực email
            ps.setString(8, user.getVerificationToken());

            // 3. Check kết quả trả về
            int result = ps.executeUpdate();

            return result > 0;


        } catch (Exception e) {
            System.out.println("Error at insertRegister" + e.getMessage());
            return false;
        }

    }

    public boolean emailExist(String email) throws SQLException {
        String sql = "SELECT 1 FROM Users WHERE email = ?";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();


        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public User getUserByToken(String token) {
        User user = null;
        String sql = "SELECT * FROM Users WHERE VerificationToken = ?";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, token);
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
    public boolean verifyEmail(String email) {
        String sql = "UPDATE Users SET IsEmailVerified = 1, VerificationToken = NULL WHERE email = ?";
        try (Connection cn = DBUtils.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, email);
            int result = ps.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();

        }
        return false;
    }
}
