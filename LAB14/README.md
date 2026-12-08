[README.md](https://github.com/user-attachments/files/36023565/README.md)

# LAB 5 - Hàm băm, Chứng chỉ số, BCrypt

- Họ tên: **Trần Trung Hiếu**
- MSSV: **1150080052**
- Môn học: An toàn và bảo mật thông tin
- Link YouTube : https://youtu.be/lKr-1IuyiuU

## Nội dung
| Bài | Form / lớp (package `week_05`) | Mô tả |
|---|---|---|
| 5.1 | `frm_MD5`, `MD5Util` | Băm MD5 (128 bit = 32 ký tự HEX); MD5("abc") = `900150983cd24fb0d6963f7d28e17f72` |
| 5.2 | `frm_SHA`, `SHAUtil` | Băm SHA-1 / SHA-256 / SHA-512 (40 / 64 / 128 ký tự HEX) |
| 5.3 | `frm_FileHash`, `FileHashUtil` | Kiểm tra toàn vẹn tệp bằng SHA-256: lưu `ten_tep.sha256`, Verify ra MATCH / MISMATCH |
| 5.4 | `frm_SSL`, `SSLUtil` | Tạo chứng chỉ X.509 tự ký: khóa RSA 2048 bit, chữ ký SHA256withRSA, xuất PEM (BouncyCastle) |
| 5.5 | `frm_BCrypt`, `BCryptUtil`, `UserDao` | Băm mật khẩu BCrypt (cost 12, salt ngẫu nhiên); đăng ký / đăng nhập với SQL Server |
| SQL | `frm_KetNoiSQL`, `frm_LichSu`, `DbConfig`, `HistoryDao` | Kết nối SQL Server, lưu và xem lịch sử băm (`dbo.HashHistory`, `dbo.CertificateHistory`) |
| Dùng chung | `HashUtil`, `FileTextIO` | Băm chuỗi UTF-8 / tệp (đọc từng khối 8 KB), mở - lưu tệp .txt |
| Menu | `frm_Menu` | Cửa sổ chính, mở tất cả các form |

## Cấu trúc thư mục
```
LAB14_TranTrungHieu_1150080052/
├── Lab14_CNPM1_1150080052_TranTrungHieu.docx   # báo cáo (23 hình kèm mô tả)
└── LAB5_HamBam_TranTrungHieu_1150080052/       # project Maven (NetBeans)
    ├── pom.xml
    ├── src/main/java/week_05/                   # mã nguồn
    ├── 03_SQL_SERVER/                           # script tạo CSDL, tài khoản, kiểm tra
    └── TestData/hopdong.txt                     # tệp thử cho bài 5.3
```

## Yêu cầu
- JDK 17 trở lên, Maven (NetBeans đã kèm sẵn)
- Thư viện (Maven tự tải): `mssql-jdbc 12.8.1`, `bcprov` + `bcpkix-jdk18on 1.78.1`, `jbcrypt 0.4`
- SQL Server (Express) lắng nghe TCP/IP cổng **14333**, đã bật SQL Server Authentication

## Chuẩn bị CSDL
1. Trong SSMS (Windows Authentication, server `.\SQLEXPRESS`) chạy `03_SQL_SERVER/01_TAO_CSDL.sql` để tạo database `LAB5_HamBam` và 3 bảng `HashHistory`, `PasswordUsers`, `CertificateHistory`.
2. Chạy `03_SQL_SERVER/02_TAO_TAI_KHOAN.sql` để tạo tài khoản `lab5_user` (chỉ cấp quyền SELECT, INSERT).
3. Sau khi làm bài, chạy `03_SQL_SERVER/03_KIEM_TRA.sql` để xem dữ liệu.

## Chạy chương trình
1. Mở project trong NetBeans → chuột phải project → **Clean and Build**.
2. **Run Project** (F6) mở `frm_Menu`.
3. Menu → **Kết nối SQL Server** → nhập Password của `lab5_user` → **Test Connection** (làm bước này trước để lịch sử được ghi vào SQL Server).
4. Lần lượt mở các bài 5.1 → 5.5 từ Menu; cuối cùng bấm **Xem lịch sử băm**.

Dòng lệnh: `mvn clean package`, rồi chạy lớp `week_05.frm_Menu`.

## Lưu ý bảo mật
- Mật khẩu SQL Server nhập trên form, chỉ giữ trong bộ nhớ, không ghi vào mã nguồn hay tệp (riêng script lab đặt sẵn mật khẩu mẫu, chỉ dùng trên máy cá nhân).
- Bảng `PasswordUsers` chỉ lưu chuỗi BCrypt `$2a$12$...`, không lưu mật khẩu gốc.
- Mọi câu lệnh SQL dùng `PreparedStatement` để tránh SQL Injection.
- MD5 và SHA-1 đã bị phá / lỗi thời, chỉ dùng để học; chứng chỉ tự ký chỉ dùng thử nghiệm.
