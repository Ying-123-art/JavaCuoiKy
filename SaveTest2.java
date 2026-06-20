import java.util.*;
import java.sql.*;

public class SaveTest2 {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("No DB connection");
                return;
            }
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT TOP 1 UserID FROM Users");
            int uid = -1;
            if (rs.next())
                uid = rs.getInt(1);
            System.out.println("Using userId=" + uid);
            Post p = new Post("Test save2", "Saved by SaveTest2", null, new java.util.Date());
            p.userId = uid;
            Post saved = PostDAO.save(p);
            if (saved != null)
                System.out.println("Saved OK id=" + saved.id);
            else
                System.out.println("Save failed");
            System.out.println("Total posts: " + PostDAO.findAll().size());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
