import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        System.out.println("=== TEST KẾT NỐI SQL SERVER ===\n");

        // Test 1: Kiểm tra JDBC Driver
        System.out.println("1. Kiểm tra JDBC Driver...");
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            System.out.println("   ✓ JDBC Driver tìm thấy\n");
        } catch (ClassNotFoundException e) {
            System.out.println("   ✗ JDBC Driver không tìm thấy!");
            System.out.println("   Cần tải: mssql-jdbc-X.X.X.jre11.jar\n");
            return;
        }

        // Test 2: Kiểm tra Connection String
        String url = "jdbc:sqlserver://localhost:1433;databaseName=GiuaKyjava;encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String password = "123456789";

        System.out.println("2. Thông tin kết nối:");
        System.out.println("   URL: " + url);
        System.out.println("   User: " + user);
        System.out.println("   Password: ****\n");

        // Test 3: Thử kết nối
        System.out.println("3. Cố gắng kết nối...");
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("   ✓ Kết nối thành công!\n");

            // Test 4: Kiểm tra database
            System.out.println("4. Kiểm tra database...");
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("   Database: " + metaData.getDatabaseProductName());
            System.out.println("   Version: " + metaData.getDatabaseProductVersion() + "\n");

            // Test 5: Kiểm tra bảng Users
            System.out.println("5. Kiểm tra bảng Users...");
            String query = "SELECT COUNT(*) as user_count FROM Users";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                int count = rs.getInt("user_count");
                System.out.println("   ✓ Bảng Users tồn tại");
                System.out.println("   Số user: " + count + "\n");
            }

            stmt.close();
            conn.close();
            System.out.println("=== CÓ LỖI GÌ? ===");
            System.out.println("• Kiểm tra server & port: SQL Server Service có chạy?");
            System.out.println("• Kiểm tra username & password");
            System.out.println("• Kiểm tra database GiuaKyjava có tồn tại?");
            System.out.println("• Kiểm tra bảng Users có được tạo?");

        } catch (SQLException e) {
            System.out.println("   ✗ Lỗi: " + e.getMessage());
            System.out.println("   Error Code: " + e.getErrorCode() + "\n");

            System.out.println("=== CÓ LỖI GÌ? ===");
            if (e.getMessage().contains("Connection refused")) {
                System.out.println("❌ SQL Server Service không chạy");
                System.out.println("   → Mở Services (services.msc) → Start 'SQL Server'");
            } else if (e.getMessage().contains("Login failed")) {
                System.out.println("❌ Username hoặc Password sai");
                System.out.println("   → Kiểm tra lại sa password");
            } else if (e.getMessage().contains("database")) {
                System.out.println("❌ Database 'GiuaKyjava' không tồn tại");
                System.out.println("   → Chạy script setup.sql để tạo database");
            } else if (e.getMessage().contains("unable to connect")) {
                System.out.println("❌ Không thể kết nối");
                System.out.println("   → Kiểm tra port 1433");
                System.out.println("   → Kiểm tra firewall");
            }
            e.printStackTrace();
        }
    }
}
