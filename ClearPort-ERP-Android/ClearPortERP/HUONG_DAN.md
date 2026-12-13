# ClearPort ERP – App Android (APK)

App này là "vỏ" Android: bấm biểu tượng ClearPort ERP là mở ngay web app trong Chrome
(dạng Custom Tab, có thanh màu xanh của ClearPort, không hiện thanh địa chỉ đầy đủ).
Không dùng WebView vì Google chặn đăng nhập tài khoản Google bên trong WebView.
Đăng nhập, máy ảnh quét mã, in tem… dùng chung với Chrome trên điện thoại.

## Build APK miễn phí bằng GitHub (không cần cài gì)
1. Tạo tài khoản https://github.com (nếu chưa có) → New repository → đặt tên `clearport-erp-android` → Private → Create.
2. Bấm "uploading an existing file" → kéo thả TOÀN BỘ nội dung thư mục này (kể cả thư mục `.github`) → Commit.
   (Nếu trình duyệt không kéo được thư mục ẩn `.github`: Add file → Create new file → gõ tên
   `.github/workflows/build-apk.yml` rồi dán nội dung file đó vào.)
3. Vào tab **Actions** → chọn "Build ClearPort ERP APK" → **Run workflow**. Chờ khoảng 3–5 phút.
4. Bấm vào lần chạy vừa xong → mục **Artifacts** → tải `ClearPort-ERP-APK` (file zip, trong có `app-release.apk`).

## Cài lên điện thoại Android
1. Gửi file `app-release.apk` qua Zalo / Drive / cáp vào điện thoại.
2. Mở file → cho phép "Cài ứng dụng không rõ nguồn" cho ứng dụng đang mở file (Zalo, Files…) → Cài đặt.
3. Mở **ClearPort ERP** → lần đầu đăng nhập tài khoản Google như trên Chrome → cho phép máy ảnh khi quét mã.
Yêu cầu: Android 7.0 trở lên, có Google Chrome.

## Khóa ký (nên làm để cập nhật về sau không phải gỡ app)
Không cấu hình thì APK ký bằng khóa debug ngẫu nhiên của mỗi lần build → bản sau phải gỡ bản cũ mới cài được.
Để cố định khóa: trên máy có Java, chạy
`keytool -genkeypair -v -keystore clearport.jks -alias clearport -keyalg RSA -keysize 2048 -validity 10000`
rồi trong GitHub repo → Settings → Secrets and variables → Actions → thêm 4 secret:
- `KEYSTORE_BASE64` = nội dung `base64 -w0 clearport.jks` (Windows: `certutil -encode clearport.jks out.txt`, lấy phần giữa)
- `KEYSTORE_PASSWORD`, `KEY_ALIAS` (= clearport), `KEY_PASSWORD`
Giữ file `clearport.jks` và mật khẩu cẩn thận, không đưa lên GitHub.

## Khi đổi link web app
Link nằm ở `app/src/main/res/values/strings.xml` (dòng `app_url`). Nếu chỉ "Sửa → Phiên bản mới" trong
Quản lý triển khai thì link giữ nguyên, KHÔNG cần build lại APK. Chỉ build lại khi tạo bản triển khai mới (link mới).
Muốn tăng số phiên bản app: sửa `versionCode` / `versionName` trong `app/build.gradle`.
