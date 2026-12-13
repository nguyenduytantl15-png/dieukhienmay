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


## Bật máy tính qua mạng (Wake-on-LAN)
Chỉ hoạt động khi **điện thoại cùng Wi-Fi** với máy tính (không bật được qua 4G).

Chuẩn bị 1 lần trên máy tính:
1. **BIOS/UEFI**: vào mục Power, bật "Wake on LAN" / "Power On By PCI-E" / "Resume by PCI-E".
2. **Windows**: Device Manager → Network adapters → card mạng → Properties:
   - Tab **Power Management**: tích "Allow this device to wake the computer".
   - Tab **Advanced**: bật "Wake on Magic Packet".
3. Nên **tắt Fast Startup** (Control Panel → Power Options → Choose what the power buttons do → bỏ tích "Turn on fast startup"), vì Fast Startup thường chặn Wake-on-LAN.
4. Máy nối mạng bằng **dây LAN** thì ổn định nhất; nhiều card Wi-Fi không hỗ trợ Wake-on-LAN.

Dùng trên điện thoại: tab **Cùng Wi-Fi** → nhập **MAC** (hiện ở cửa sổ chương trình, dòng "MAC") → bấm **⏻ Bật máy tính** → chờ 30–60 giây → bấm **Kết nối**. Sau lần kết nối Wi-Fi đầu tiên, app tự nhớ MAC nên lần sau không cần nhập lại.

## Bật máy tính qua Internet (dùng điện thoại cũ làm trung gian)
APK này có 2 biểu tượng: **Điều Khiển Máy** và **Bật Máy Ở Nhà**.

Chuẩn bị một điện thoại Android cũ để ở nhà:
1. Cài cùng APK này, mở biểu tượng **Bật Máy Ở Nhà**.
2. Nhập **ID** và **MAC** của máy tính (giống thông tin trên cửa sổ PC), bấm **Bắt đầu chờ lệnh**.
3. Bấm **Tắt tối ưu pin** và chọn Cho phép, để điện thoại không tự tắt app.
4. Cắm sạc, nối Wi-Fi nhà (cùng mạng với máy tính), để yên.

Khi ở xa: mở **Điều Khiển Máy** → tab **Qua Internet** → nhập ID → bấm **⏻ Bật máy tính**. Lệnh đi qua ntfy.sh tới điện thoại ở nhà, điện thoại đó phát tín hiệu Wake-on-LAN bật máy. Chờ ~1 phút rồi bấm Kết nối.

Vẫn cần bật sẵn Wake-on-LAN trong BIOS và card mạng như phần trên. Máy tính nối dây LAN sẽ ổn định nhất.

**Mã bảo vệ:** trong "Bật Máy Ở Nhà" có ô mật khẩu. Nếu nhập đúng mật khẩu máy tính thì chỉ người biết mật khẩu mới ra lệnh bật máy được (app gửi chuỗi mã hóa, không gửi mật khẩu thật). Khi ở xa, nhập mật khẩu vào ô Mật khẩu trước khi bấm Bật máy tính. Để trống cả hai nếu không cần.

## Nút nguồn, Clipboard, Chép file (bản 4.2)
Khi đang điều khiển, trên thanh công cụ có thêm 3 nút:
- **⏻ Nguồn**: khóa màn hình, cho máy ngủ, đăng xuất, khởi động lại, tắt máy (bấm nút 2 lần để xác nhận).
- **📋 Clipboard**: lấy nội dung copy từ máy tính về điện thoại, hoặc gửi từ điện thoại lên máy tính.
- **📁 Chép file**: duyệt ổ đĩa/thư mục của máy tính, bấm file để tải về điện thoại (lưu ở thư mục Download), hoặc bấm "Gửi file" để đưa file từ điện thoại lên thư mục đang mở.

Cập nhật: đổi `pc/server.py`, `pc/web/index.html` và thư mục `android`. Build lại cả .exe lẫn APK.

## Khóa máy riêng (bản 4.8)
Trong bảng ⏻ Nguồn có 2 nút mới:
- **🔐 Khóa máy (chỉ mở bằng mật khẩu)**: máy tính hiện màn hình khóa phủ kín, chặn Alt+Tab và phím Windows. Chỉ mở được khi nhập đúng **mật khẩu máy tính** (gõ trên máy) hoặc bấm **🔓 Mở khóa máy** từ điện thoại.
- Khác với "Khóa màn hình Windows" (khóa về màn hình đăng nhập Windows bình thường).

Lưu ý: tổ hợp Ctrl+Alt+Del là của Windows nên không chặn được hoàn toàn; người dùng tinh ý vẫn có thể mở Task Manager qua đó. Với học sinh thì mức khóa này là đủ.
Chỉ đổi `pc/server.py` và `pc/web/index.html`, build lại .exe. **Không cần build lại APK** (nút mới nằm trong màn hình điều khiển do máy tính cung cấp).