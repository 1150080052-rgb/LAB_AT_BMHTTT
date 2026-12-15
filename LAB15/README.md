[README.md](https://github.com/user-attachments/files/36369255/README.md)

# LAB 6 - An toàn mạng và giám sát hệ thống

- Họ tên: **Trần Trung Hiếu**
- MSSV: **1150080052**
- Lớp: CNPM1
- Link YouTube: https://youtu.be/4nCUl3S7xMk

## Nội dung
| Bài | Tệp | Mô tả |
|---|---|---|
| Môi trường | `hello.py`, `python_co_ban.py`, `kiem_tra_moi_truong.py` | Kiểm tra Python, thư viện, Npcap và card Loopback |
| 01 | `webserver/` | Web server `http.server`: văn bản, phân nhánh 200/404, trang HTML |
| 02 | `netscanner/network_scanner.py` | Gửi ARP tới gateway, đối chiếu MAC với `arp -a` |
| 03 | `netcapture/network_capture.py` | Bắt gói TCP cổng 8080 trên loopback |
| 04 | `portscanner/port_scanner.py` | Kiểm tra cổng 80, 443, 8080 trước và sau khi dừng server |
| 05 | `icmp/` | Bắt gói ping, sửa payload trên bản sao, tính lại checksum |
| 06 | `monitor/` | Ghi log CPU, RAM, ổ đĩa, mạng; tạo thông báo ngoại tuyến |

## Yêu cầu
- Windows 10/11, Python 3.12, Npcap

## Cách chạy
```powershell
py -3.12 -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe .\kiem_tra_moi_truong.py
.\.venv\Scripts\python.exe .\webserver\webserver-html.py
```

## Ghi chú
- Bài 06 thực hiện theo nhánh ngoại tuyến: chỉ kiểm tra việc tạo bản tin, chưa kiểm chứng gửi và nhận tin Telegram thật.
- Gói ICMP đã sửa chỉ lưu ra tệp, không gửi lên mạng.
- Chỉ chạy trên máy cá nhân và mạng riêng được phép quản lý.
