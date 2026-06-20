import java.sql.*;
import java.util.*;

public class PostDAO {

    public static List<Post> findAll() {
        List<Post> list = new ArrayList<>();
        String sql = "SELECT PostID, Title, Description, ImageUrl, CreatedAt, UserID FROM Posts ORDER BY CreatedAt DESC";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("PostID");
                String title = rs.getString("Title");
                String desc = rs.getString("Description");
                String img = rs.getString("ImageUrl");
                Timestamp ts = rs.getTimestamp("CreatedAt");
                java.util.Date created = ts != null ? new java.util.Date(ts.getTime()) : new java.util.Date();
                int userId = rs.getInt("UserID");
                list.add(new Post(id, title, desc, img, created, userId));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<Post> findByUserId(int userId) {
        List<Post> list = new ArrayList<>();
        String sql = "SELECT PostID, Title, Description, ImageUrl, CreatedAt, UserID FROM Posts WHERE UserID = ? ORDER BY CreatedAt DESC";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("PostID");
                    String title = rs.getString("Title");
                    String desc = rs.getString("Description");
                    String img = rs.getString("ImageUrl");
                    Timestamp ts = rs.getTimestamp("CreatedAt");
                    java.util.Date created = ts != null ? new java.util.Date(ts.getTime()) : new java.util.Date();
                    int uid = rs.getInt("UserID");
                    list.add(new Post(id, title, desc, img, created, uid));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static Post save(Post p) {
        String sql = "INSERT INTO Posts(Title, Description, ImageUrl, CreatedAt, UserID) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.title);
            ps.setString(2, p.description);
            ps.setString(3, p.imageUrl);
            ps.setTimestamp(4, new Timestamp(p.createdAt.getTime()));
            ps.setInt(5, p.userId);
            int affected = ps.executeUpdate();
            if (affected == 0)
                return null;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    p.id = keys.getInt(1);
                }
            }
            return p;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean update(Post p) {
        String sql = "UPDATE Posts SET Title=?, Description=?, ImageUrl=? WHERE PostID=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.title);
            ps.setString(2, p.description);
            ps.setString(3, p.imageUrl);
            ps.setInt(4, p.id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean delete(int postId) {
        String sql = "DELETE FROM Posts WHERE PostID = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, postId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
