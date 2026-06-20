import java.sql.*;

public class UserDAO {
    public static String findEmailById(int userId) {
        User user = findById(userId);
        return user == null ? "Khách" : user.email;
    }

    public static User findById(int userId) {
        if (userId <= 0) {
            return null;
        }
        String sql = "SELECT UserID, Email FROM Users WHERE UserID = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getInt("UserID"), rs.getString("Email"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
