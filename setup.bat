@echo off
REM Script để tải JDBC Driver cho SQL Server
REM Chạy file này trong thư mục d:\Java\

echo =========================================
echo   TẢI JDBC DRIVER SQL SERVER
echo =========================================
echo.

REM Kiểm tra nếu driver đã tồn tại
if exist "mssql-jdbc-12.4.1.jre11.jar" (
    echo [OK] JDBC Driver đã tồn tại!
    echo.
    goto compile
)

echo [INFO] Bắt đầu tải JDBC Driver...
echo.

REM Tải driver từ Maven Central
echo Tải từ: https://github.com/Microsoft/mssql-jdbc/releases
powershell -Command "(New-Object System.Net.ServicePointManager).SecurityProtocol = [System.Net.SecurityProtocolType]::Tls12; (New-Object Net.WebClient).DownloadFile('https://github.com/Microsoft/mssql-jdbc/releases/download/v12.4.1/mssql-jdbc-12.4.1.jre11.jar', 'mssql-jdbc-12.4.1.jre11.jar')"

if %errorlevel% equ 0 (
    echo.
    echo [OK] Tải thành công!
) else (
    echo.
    echo [ERROR] Tải thất bại!
    echo Vui lòng tải thủ công từ:
    echo https://github.com/Microsoft/mssql-jdbc/releases
    echo.
    pause
    exit /b 1
)

:compile
echo.
echo =========================================
echo   COMPILE CÁC FILE JAVA
echo =========================================
echo.

REM Compile tất cả các file Java
echo Đang compile...
javac -cp mssql-jdbc-12.4.1.jre11.jar DBConnection.java Login.java Register.java TestDB.java

if %errorlevel% equ 0 (
    echo [OK] Compile thành công!
    echo.
    echo =========================================
    echo   CHẠY TEST DATABASE
    echo =========================================
    echo.
    
    REM Chạy TestDB
    java -cp .;mssql-jdbc-12.4.1.jre11.jar TestDB
) else (
    echo [ERROR] Compile thất bại!
    pause
    exit /b 1
)

echo.
pause
