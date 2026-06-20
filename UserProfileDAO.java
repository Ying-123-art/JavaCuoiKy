import java.sql.*;

public class UserProfileDAO {
    public static UserProfile findByUserId(int userId) {
        if (userId <= 0)
            return null;
        String sql = "SELECT ProfileID, FullName, PhoneNumber, Email, Address, Hometown, Age, UserID, AvatarUrl FROM UserProfile WHERE UserID = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserProfile(
                            rs.getInt("ProfileID"),
                            rs.getString("FullName"),
                            rs.getString("PhoneNumber"),
                            rs.getString("Email"),
                            rs.getString("Address"),
                            rs.getString("Hometown"),
                            rs.getInt("Age"),
                            rs.getInt("UserID"),
                            rs.getString("AvatarUrl"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean saveOrUpdate(UserProfile profile) {
        if (profile == null || profile.userId <= 0) {
            return false;
        }

        String insertSql = "INSERT INTO UserProfile (FullName, PhoneNumber, Email, Address, Hometown, Age, UserID, AvatarUrl) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String updateSql = "UPDATE UserProfile SET FullName = ?, PhoneNumber = ?, Email = ?, Address = ?, Hometown = ?, Age = ?, AvatarUrl = ? WHERE UserID = ?";
        String existsSql = "SELECT ProfileID FROM UserProfile WHERE UserID = ?";

        try (Connection conn = DBConnection.getConnection()) {
            try (PreparedStatement checkStmt = conn.prepareStatement(existsSql)) {
                checkStmt.setInt(1, profile.userId);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) {
                        int existingProfileId = rs.getInt("ProfileID");
                        profile.profileId = existingProfileId;
                        try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                            ps.setString(1, profile.fullName);
                            ps.setString(2, profile.phoneNumber);
                            ps.setString(3, profile.email);
                            ps.setString(4, profile.address);
                            ps.setString(5, profile.hometown);
                            ps.setInt(6, profile.age);
                            ps.setString(7, profile.avatarUrl);
                            ps.setInt(8, profile.userId);
                            return ps.executeUpdate() > 0;
                        }
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, profile.fullName);
                ps.setString(2, profile.phoneNumber);
                ps.setString(3, profile.email);
                ps.setString(4, profile.address);
                ps.setString(5, profile.hometown);
                ps.setInt(6, profile.age);
                ps.setInt(7, profile.userId);
                ps.setString(8, profile.avatarUrl);
                int affected = ps.executeUpdate();
                if (affected > 0) {
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) {
                            profile.profileId = rs.getInt(1);
                        }
                    }
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
