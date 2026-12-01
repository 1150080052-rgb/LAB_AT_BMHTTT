-- LAB 4 - Trần Trung Hiếu - MSSV 1150080052
-- Chạy trong SQL Server Management Studio (SSMS). Chỉ lưu sự kiện thao tác,
-- KHÔNG lưu plaintext, private key hay shared secret.
-- LƯU Ý: thay <MAT_KHAU_LAB> bằng mật khẩu của tài khoản lab4_user trước khi chạy (không đưa mật khẩu thật lên GitHub).

-- ===== 01. Tạo database và bảng =====
USE master;
GO
IF DB_ID(N'LAB4_DHSocket') IS NULL
BEGIN
    CREATE DATABASE LAB4_DHSocket;
END;
GO
USE LAB4_DHSocket;
GO
IF OBJECT_ID(N'dbo.EventHistory', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.EventHistory (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        event_time DATETIME2(0) NOT NULL DEFAULT SYSDATETIME(),
        actor NVARCHAR(80) NOT NULL,
        action_name NVARCHAR(100) NOT NULL,
        result_status NVARCHAR(50) NOT NULL
    );
END;
GO
SELECT DB_NAME() AS CurrentDatabase;
SELECT name FROM sys.tables WHERE name = N'EventHistory';
GO

-- ===== 02. Tạo tài khoản lab4_user (chỉ dùng trên máy cá nhân) =====
USE master;
GO
IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name = N'lab4_user')
BEGIN
    CREATE LOGIN lab4_user WITH PASSWORD = N'<MAT_KHAU_LAB>', CHECK_POLICY = ON;
END;
GO
USE LAB4_DHSocket;
GO
IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name = N'lab4_user')
BEGIN
    CREATE USER lab4_user FOR LOGIN lab4_user;
END;
GO
GRANT SELECT, INSERT ON dbo.EventHistory TO lab4_user;
GO
