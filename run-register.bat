@echo off
cd /d d:\Java
if not exist "mssql-jdbc-12.4.1.jre11.jar" (
    echo [ERROR] JDBC driver khong tim thay.
    echo Vui long chay setup.bat de tai driver.
    pause
    exit /b 1
)
java -cp .;mssql-jdbc-12.4.1.jre11.jar Register
pause
