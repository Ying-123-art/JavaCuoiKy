@echo off
REM Compile tất cả file Java

cd d:\Java

REM Kiểm tra driver
if not exist "mssql-jdbc-12.4.1.jre11.jar" (
    if not exist "mssql-jdbc-11.2.3.jre11.jar" (
        echo [ERROR] JDBC Driver không tìm thấy!
        echo Chạy setup.bat để tải driver
        pause
        exit /b 1
    ) else (
        set DRIVER=mssql-jdbc-11.2.3.jre11.jar
    )
) else (
    set DRIVER=mssql-jdbc-12.4.1.jre11.jar
)

echo [INFO] Đang compile tất cả file Java...
javac -cp %DRIVER% *.java

if %errorlevel% equ 0 (
    echo.
    echo [OK] Compile thành công!
    echo.
    echo Bây giờ bạn có thể chạy:
    echo   - run-login.bat
    echo   - run-register.bat
    echo   - run-test.bat
) else (
    echo [ERROR] Compile thất bại!
)

pause
