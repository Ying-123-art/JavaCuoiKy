import java.sql.*;

public class DBConnection {
    // SQL Server connection details
    private static final String SERVER = "localhost"; // Thay đổi nếu cần
    private static final int PORT = 1433; // Port mặc định SQL Server
    private static final String DATABASE = "GiuaKyjava";
    private static final String USERNAME = "sa"; // Thay đổi username nếu cần
    private static final String PASSWORD = "123456789"; // Nhập password của bạn
    private static final String INSTANCE = "SQLEXPRESS"; // Thay đổi instance nếu cần

    // JDBC URL
    private static final String URL = "jdbc:sqlserver://" + SERVER + ":" + PORT
            + ";databaseName=" + DATABASE
            + ";encrypt=true;trustServerCertificate=true;";

    // Lấy kết nối
    public static Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("SQL Server JDBC Driver không tìm thấy!");
            System.out.println("Vui lòng tải: mssql-jdbc-X.X.X.jre11.jar");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối database: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    // Test kết nối
    public static void testConnection() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✓ Kết nối SQL Server thành công!");
                DatabaseMetaData metaData = conn.getMetaData();
                System.out.println("Database: " + metaData.getDatabaseProductName());
            } else {
                System.out.println("✗ Kết nối thất bại!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Đóng kết nối
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
