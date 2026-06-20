# Hướng Dẫn Kết Nối SQL Server

## 1. Tải JDBC Driver cho SQL Server

Tải file: **mssql-jdbc-X.X.X.jre11.jar**

- Từ: https://github.com/Microsoft/mssql-jdbc/releases
- Hoặc: https://mvnrepository.com/artifact/com.microsoft.sqlserver/mssql-jdbc

Giải nén và copy file `.jar` vào thư mục `d:\Java\`

## 2. Compile với JDBC Driver

```bash
cd d:\Java
javac -cp mssql-jdbc-X.X.X.jre11.jar DBConnection.java Login.java Register.java
```

## 3. Chạy ứng dụng

```bash
java -cp .;mssql-jdbc-X.X.X.jre11.jar Login
```

## 4. Cấu hình Database Connection

Mở file `DBConnection.java` và điều chỉnh:

```java
private static final String SERVER = "localhost";          // IP/hostname của SQL Server
private static final int PORT = 1433;                      // Port SQL Server
private static final String DATABASE = "GiuaKyjava";       // Tên database
private static final String USERNAME = "sa";               // Username của SQL Server
private static final String PASSWORD = "";                 // Password của SQL Server
private static final String INSTANCE = "SQLEXPRESS";       // Instance name (nếu có)
```

## 5. Tạo Database

1. **Mở SQL Server Management Studio**
2. **Chạy script `setup.sql`** để tạo database và bảng Users
3. **Hoặc chạy các câu lệnh sau:**

```sql
-- Tạo database
CREATE DATABASE GiuaKyjava;

-- Tạo bảng Users
USE GiuaKyjava;
CREATE TABLE Users (
    UserID INT PRIMARY KEY IDENTITY(1,1),
    Email NVARCHAR(100) NOT NULL UNIQUE,
    Password NVARCHAR(100) NOT NULL,
    CreatedAt DATETIME DEFAULT GETDATE()
);
```

## 6. Test Kết Nối

Trong `DBConnection.java`, chạy method `testConnection()`:

```java
public static void main(String[] args) {
    DBConnection.testConnection();
}
```

## 7. Test Đăng Nhập / Đăng Ký

- **Compile tất cả:**

  ```bash
  javac -cp mssql-jdbc-X.X.X.jre11.jar *.java
  ```

- **Chạy ứng dụng:**

  ```bash
  java -cp .;mssql-jdbc-X.X.X.jre11.jar Login
  ```

- **Test Đăng Ký:** Email → Password → Xác nhận mật khẩu
- **Test Đăng Nhập:** Sử dụng email/password vừa đăng ký

## 8. Lưu Ý

- **Password Hashing:** Hiện tại password được lưu plaintext. Để bảo mật, nên sử dụng hashing (BCrypt, SHA-256)
- **Connection String:** Nếu SQL Server có tên instance khác, thay đổi `INSTANCE` trong DBConnection
- **Driver Version:** Tải phiên bản JDBC driver phù hợp với phiên bản JDK của bạn

## 9. Những Lỗi Thường Gặp

| Lỗi                                                                    | Giải Pháp                              |
| ---------------------------------------------------------------------- | -------------------------------------- |
| `ClassNotFoundException: com.microsoft.sqlserver.jdbc.SQLServerDriver` | Chưa tải JDBC driver                   |
| `Connection refused`                                                   | SQL Server chưa chạy hoặc port sai     |
| `Database not found`                                                   | Chưa tạo database "GiuaKyjava"         |
| `Timeout expired`                                                      | Kiểm tra firewall và username/password |

## 10. Cấu Trúc Database

```
Database: GiuaKyjava
└── Table: Users
    ├── UserID (int, Primary Key, Auto Increment)
    ├── Email (nvarchar(100), NOT NULL, UNIQUE)
    ├── Password (nvarchar(100), NOT NULL)
    └── CreatedAt (datetime, Default: GETDATE())
```

---

**Hỗ trợ:** Nếu có vấn đề, kiểm tra:\*\*

1. ✓ JDBC driver có trong classpath
2. ✓ SQL Server Service đang chạy
3. ✓ Database và bảng đã tạo
4. ✓ Username/Password chính xác
5. ✓ Firewall cho phép cổng 1433
