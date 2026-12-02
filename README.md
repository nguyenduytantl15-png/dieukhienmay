# Điều Khiển Máy (Wi-Fi + Internet)

Điều khiển máy tính Windows bằng điện thoại Android, giống UltraViewer nhưng chạy trong mạng Wi-Fi nhà.

## Cấu trúc
- `pc/` – chương trình cho máy tính (`server.py` + `web/index.html`)
- `android/` – app Android (APK)
- `.github/workflows/build.yml` – GitHub tự build ra **APK** và **DieuKhienMay.exe**

## Build trên GitHub
1. Tạo repo mới, tải **toàn bộ** thư mục này lên (giữ nguyên cả thư mục `.github`).
2. Vào tab **Actions** → đợi "Build APK va EXE" chạy xong (khoảng 3–5 phút).
3. Bấm vào lần chạy → mục **Artifacts** → tải `DieuKhienMay-APK` (cho điện thoại) và `DieuKhienMay-PC` (cho máy tính).

## Sử dụng
1. Máy tính: chạy `DieuKhienMay.exe`. Windows hỏi tường lửa → chọn **Allow** (mạng Private).
2. Cửa sổ hiện **IP** và **mật khẩu 6 số**.
3. Điện thoại: mở app, nhập IP + mật khẩu → Kết nối.
   (Không cài app vẫn dùng được: mở Chrome trên điện thoại, vào `http://IP:8765`)

## Qua Internet
- Máy tính có **ID 9 số cố định** (lưu trong `id.txt` cạnh file .exe — đừng xóa).
- Chương trình tự mở đường hầm Cloudflare (miễn phí, không cần mở port modem) và đăng ký địa chỉ theo ID qua ntfy.sh.
- Điện thoại: tab **Qua Internet** → nhập ID + mật khẩu. Dùng 4G hay Wi-Fi khác đều được.
- Nên đặt mật khẩu cố định dài (8 số trở lên) trong `matkhau.txt` khi dùng qua Internet.

## Mật khẩu & khởi động cùng Windows
- Lần đầu chạy, chương trình tự tạo **mật khẩu cố định 8 số** (lưu trong `matkhau.txt`) và tự bật **khởi động cùng Windows**.
- Trong cửa sổ chương trình: phím **K** bật/tắt khởi động cùng Windows, **P** đổi mật khẩu, **I** hiện lại thông tin.
- Chương trình **chạy ẩn**: không hiện cửa sổ đen, chỉ có một biểu tượng nhỏ ở **khay hệ thống** (góc phải thanh Taskbar, cạnh đồng hồ — có thể bấm mũi tên ⌃ để thấy).
- **Bấm chuột phải** vào biểu tượng đó để: xem ID/mật khẩu, hiện/ẩn cửa sổ, bật tắt khởi động cùng Windows, hoặc Thoát.
- Lần chạy đầu tiên sẽ hiện một hộp thoại báo ID và mật khẩu.
- Muốn chạy hiện cửa sổ như trước: tạo file `caidat.json` cạnh file .exe với nội dung `{"hidden": false}`.
- Nên để file .exe ở một thư mục cố định (ví dụ `D:\DieuKhienMay`) rồi mới chạy lần đầu.

## Thao tác
| Chế độ Touchpad | Chế độ Chạm trực tiếp |
|---|---|
| Kéo 1 ngón: di chuột | Chạm: click tại chỗ chạm |
| Chạm: chuột trái | Kéo 1 ngón: kéo thả / bôi đen |
| **Nhấn giữ: chuột phải** | **Nhấn giữ: chuột phải** |
| Nhấn giữ rồi kéo: kéo thả | |

Cả hai chế độ: chạm 2 ngón = chuột phải, kéo 2 ngón = cuộn, chụm/mở 2 ngón = phóng to. Nút **Phải** trên thanh công cụ cũng là chuột phải. Nút ⌨️ mở bàn phím (gõ được tiếng Việt) và hàng phím Ctrl+C, Alt+Tab, Win…

## Lưu ý
- Nếu Windows Defender chặn file .exe (hay gặp với file đóng gói PyInstaller): chọn "More info → Run anyway", hoặc chạy bằng Python: cài Python, rồi bấm đúp `pc/chay.bat`.
- Không điều khiển được cửa sổ chạy quyền Admin / hộp thoại UAC, trừ khi chạy chương trình bằng "Run as administrator".
- Chỉ hiện màn hình chính nếu máy có nhiều màn hình.
