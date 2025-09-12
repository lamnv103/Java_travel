# 🏖️ Java_Travel – Ứng dụng Du Lịch Đà Nẵng

## 📋 Giới thiệu

Java_Travel là ứng dụng máy tính dùng **Java Swing** dành cho người dùng muốn:

- Xem thông tin và địa chỉ các điểm du lịch nổi bật tại Đà Nẵng.  
- Đặt **đồ ăn** và **khách sạn** thông qua ứng dụng (nếu tích hợp backend & CSDL thực tế).  
- Xem lại lịch sử đơn hàng đã đặt, xem chi tiết đơn hàng.  
- Thống kê biểu đồ về các đơn đặt hàng hoặc khách sạn (nếu có dữ liệu phù hợp để thống kê).  
- Theo dõi **thời tiết** từng vùng miền (nếu API thời tiết được tích hợp).  

---

## 📂 Cấu trúc thư mục hiện tại

Dựa trên dự án bạn up lên GitHub, cấu trúc file/folder như sau:

```
Java_travel/
│-- .idea/                   # Cấu hình IDE IntelliJ IDEA (nếu dùng IDEA)
│-- .metadata/                # Metadata của Eclipse
│-- .settings/                # Cấu hình dự án Eclipse
│-- bin/                      # Các file biên dịch (.class) nếu bạn build
│-- downloads/                # Thư mục dùng để lưu file tải về
│-- fonts/                    # Font chữ dùng trong giao diện
│-- server_downloads/         # Thư mục lưu tài nguyên server tải về
│-- server_temp/              # Thư mục temp cho server
│-- src/                      # Source code Java
│-- temp/                     # Thư mục tạm (các file phát sinh)
│-- .classpath                # File cấu hình classpath Eclipse
│-- .project                  # File cấu hình project Eclipse
│-- DACS_1.iml                # File cấu hình IntelliJ IDEA module
│-- jcalendar-1.4.jar         # Thư viện chọn ngày tháng
```

---

## ⚙️ Công nghệ & thư viện sử dụng

- **Java**  
- **Java Swing** cho giao diện.  
- **jcalendar-1.4.jar** để chọn ngày tháng (calendar picker).  
- Cơ sở dữ liệu: bạn cần tích hợp MySQL hoặc SQLite (cần rõ hơn nếu có file cấu hình CSDL).  
- API thời tiết: nếu bạn đã hoặc sẽ tích hợp.  
- Thư viện biểu đồ: nếu có dùng (như JFreeChart hoặc thư viện tương tự).  

---

## 🔧 Hướng dẫn cài đặt & chạy

1. Clone repo này về máy:

   ```bash
   git clone https://github.com/lamnv103/Java_travel.git
   ```

2. Mở trong IDE (Eclipse hoặc IntelliJ IDEA).  

3. Nếu dùng Eclipse: đảm bảo có thư viện `jcalendar-1.4.jar` được thêm vào Build Path.  

4. Thiết lập kết nối tới cơ sở dữ liệu (nếu có): tạo database, bảng, cấu hình URL, username & password trong file cấu hình (ví dụ `db.properties` hoặc tương tự).  

5. Chạy ứng dụng từ `src/` (tìm class `Main` hoặc class chứa `public static void main(String[] args)`).

---

## ✅ Những gì nên bổ sung để hoàn thiện hơn

- File mô tả **cấu trúc database** (ERD) — các bảng như Users, Orders, Hotels, Foods,…  
- Tài liệu mô tả các **use case** chính.  
- Ví dụ ảnh giao diện (screenshots) các màn hình: xem điểm du lịch, đặt khách sạn, đơn đặt hàng, thống kê.  
- Hướng dẫn API thời tiết nếu đã tích hợp — endpoint sử dụng, cách lấy key, parse dữ liệu.  
- Biểu đồ thống kê (nếu có): mô tả thư viện, các loại biểu đồ, dữ liệu đầu vào.

---

## 📝 Thông tin tác giả và bản quyền

- **Tác giả**: lamnv103  
- Năm: 2025  
- Môn học / đồ án cá nhân (nếu có)  
