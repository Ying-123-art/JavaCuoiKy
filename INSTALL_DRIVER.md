# 🚀 HƯỚNG DẪN TẢI JDBC DRIVER

## 🔧 Cách 1: Sử dụng Script Tự Động (Dễ Nhất)

### Bước 1: Chạy script setup

```bash
# Mở Command Prompt và chạy:
cd d:\Java
setup.bat
```

Script sẽ:

- ✓ Tải JDBC Driver tự động
- ✓ Compile tất cả file Java
- ✓ Test kết nối database

---

## 📥 Cách 2: Download Thủ Công

### Bước 1: Truy cập GitHub

Vào: **https://github.com/Microsoft/mssql-jdbc/releases**

### Bước 2: Tải driver mới nhất

- Tìm phiên bản mới nhất (ví dụ: v12.4.1)
- Download file: **mssql-jdbc-12.4.1.jre11.jar**

### Bước 3: Sao chép vào thư mục dự án

```
d:\Java\
├── mssql-jdbc-12.4.1.jre11.jar  ← Đặt file tại đây
├── DBConnection.java
├── Login.java
├── Register.java
└── TestDB.java
```

### Bước 4: Compile & Chạy

```bash
cd d:\Java

# Compile tất cả file
javac -cp mssql-jdbc-12.4.1.jre11.jar *.java

# Chạy test
java -cp .;mssql-jdbc-12.4.1.jre11.jar TestDB
```

---

## 📁 Cách 3: Sử dụng Maven (Nếu có Maven)

Tạo file `pom.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project>
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.login</groupId>
    <artifactId>login-app</artifactId>
    <version>1.0</version>

    <dependencies>
        <dependency>
            <groupId>com.microsoft.sqlserver</groupId>
            <artifactId>mssql-jdbc</artifactId>
            <version>12.4.1</version>
        </dependency>
    </dependencies>
</project>
```

Chạy:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="TestDB"
```

---

## ✅ Kiểm tra Driver Đã Cài Đặt Chưa

Chạy lệnh này:

```bash
cd d:\Java
java -cp mssql-jdbc-12.4.1.jre11.jar com.microsoft.sqlserver.jdbc.SQLServerDriver
```

Nếu không có lỗi = Driver OK ✓

---

## 🎯 Tiếp theo sau khi tải Driver:

1. ✓ Đảm bảo SQL Server Service đang chạy
2. ✓ Chạy script setup.sql để tạo database
3. ✓ Cập nhật username/password trong DBConnection.java
4. ✓ Compile và chạy TestDB để test kết nối
5. ✓ Nếu OK, chạy ứng dụng:
   ```bash
   java -cp .;mssql-jdbc-12.4.1.jre11.jar Login
   ```

---

## 🆘 Nếu Vẫn Lỗi:

1. **Kiểm tra file jar có trong d:\Java\?**

   ```bash
   dir d:\Java\*.jar
   ```

2. **Kiểm tra tên file chính xác:**
   - Có thể là `mssql-jdbc-11.2.3.jre11.jar` hoặc `mssql-jdbc-12.4.1.jre11.jar`
   - Update trong lệnh compile nếu cần

3. **Kiểm tra JDK version:**
   ```bash
   java -version
   ```

   - Nếu Java 8: dùng `jre8.jar`
   - Nếu Java 11+: dùng `jre11.jar`

---

## 💡 Tip: Simplified Setup

Để không phải gõ `-cp` mỗi lần, tạo file batch này:

**run-login.bat:**

```batch
@echo off
cd d:\Java
java -cp .;mssql-jdbc-12.4.1.jre11.jar Login
```

**run-register.bat:**

```batch
@echo off
cd d:\Java
java -cp .;mssql-jdbc-12.4.1.jre11.jar Register
```

**run-test.bat:**

```batch
@echo off
cd d:\Java
java -cp .;mssql-jdbc-12.4.1.jre11.jar TestDB
```

Sau đó chỉ cần double-click file .bat để chạy! 🎉

---

Hãy chạy `setup.bat` và cho tôi biết kết quả! 🚀
