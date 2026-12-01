
# LAB 4 - Trao đổi khóa Diffie-Hellman và TCP Socket

- Họ tên: **Trần Trung Hiếu**
- MSSV: **1150080052**
- Môn học: An toàn và bảo mật thông tin
- Link YouTube : https://youtu.be/Gi--aOTerSQ

## Nội dung
| Bài | Form / lớp | Mô tả |
|---|---|---|
| 4.1 | `frm_Alice`, `frm_Bob` | Trao đổi khóa Diffie-Hellman 2048 bit qua tệp `data_lab4` (`A.pub`, `B.pub`); mỗi bên tự tính bí mật chung, so sánh vân tay SHA-256 |
| 4.1 | `frm_DESCS` | Mã hóa/giải mã DES-CBC bằng khóa suy ra từ bí mật chung (`A.txt`, `B.txt`) |
| 4.2 | `frm_socket_Server`, `frm_socket_Client` | TCP Socket (cổng 12345): bắt tay Diffie-Hellman, khóa phiên AES-GCM, gửi/nhận thông điệp mã hóa |
| 4.2 | `socket_Server`, `socket_Client` | Phiên bản dòng lệnh (CLI) của Server/Client |
| SQL | `frm_KetNoiSQL`, `frm_LichSu`, `HistoryDao`, `DbConfig` | Kết nối SQL Server, ghi và xem lịch sử sự kiện (`dbo.EventHistory`) |
| Menu | `frm_Menu` | Mở tất cả các form |

Không lưu bản rõ, khóa riêng hay bí mật chung vào cơ sở dữ liệu hoặc tệp.

## Yêu cầu
- JDK 17 trở lên, Maven (NetBeans đã kèm sẵn)
- SQL Server (Express) lắng nghe TCP/IP cổng **14333**, đã bật SQL Server Authentication

## Chuẩn bị CSDL
1. Mở `sql/LAB4_DHSocket.sql` trong SSMS, thay `<MAT_KHAU_LAB>` bằng mật khẩu bạn chọn, rồi Execute.
2. Kiểm tra bằng `sql/03_Kiem_Tra.sql`.

## Chạy chương trình
1. Mở project trong NetBeans → chuột phải project → **Clean and Build**.
2. **Run Project** (F6) mở `frm_Menu`.
3. Menu → **Kết nối SQL Server** → nhập Password của `lab4_user` → **Test Connection** (làm bước này trước để lịch sử được ghi vào SQL Server).
4. Bài 4.1: Alice's Key Generate → Bob's Key Generate → mỗi bên Display → Make Secret Key → Encrypt Secret Key; sau đó mở DESCS để mã hóa bằng khóa Alice và giải mã bằng khóa Bob.
5. Bài 4.2: Socket Server → Start; Socket Client → Connect → Send to Server.
6. **Xem lịch sử** để đối chiếu các sự kiện.

Dòng lệnh: `mvn clean package`, rồi chạy các lớp `week_04.socket_Server` và `week_04.socket_Client`.

## Lưu ý bảo mật
- Mật khẩu SQL Server nhập trên form, chỉ giữ trong bộ nhớ, không ghi vào mã nguồn hay tệp.
- Thư mục `data_lab4` (khóa thử) và `target/` đã được loại khỏi Git (`.gitignore`).

## Hình ảnh kết quả
Xem thư mục `images/` và báo cáo Word kèm theo.
