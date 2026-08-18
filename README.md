# TravelEase - AI Booking Request Extraction Service (Spring AI)

Hệ thống Spring Boot trích xuất thông tin đặt phòng từ hội thoại tiếng Việt tự nhiên của khách hàng thành DTO có cấu trúc (`BookingRequestDTO`), validate dữ liệu bằng `@Validated`/`@Valid`, và lưu vào CSDL MySQL.

## Tính năng nổi bật
1. **Multi-profile AI Support**:
   - `local`: Sử dụng Ollama chạy mô hình AI local (Llama3/Qwen2.5).
   - `cloud`: Sử dụng mô hình Cloud (Gemini / OpenRouter) qua giao thức OpenAI API.
   - `gemini` & `openrouter`: Cấu hình chuyên biệt cho Gemini API / OpenRouter API.
2. **BeanOutputConverter & Structured Output**:
   - Tự động hướng dẫn AI trả về đúng chuẩn JSON khớp cấu trúc `BookingRequestDTO`.
   - Cấu hình `Temperature` và `Top-P` ở mức thấp (0.1) giúp nâng cao độ chính xác.
3. **Data Validation & Persistence**:
   - `@Validated` ở level Service class, `@Valid` tại tham số phương thức `processAndSaveBooking`.
   - Kiểm tra các ràng buộc: `@NotBlank`, `@NotNull`, `@Min`, `@FutureOrPresent`...
   - Tự động lưu bản ghi hợp lệ vào MySQL qua Spring Data JPA (`Booking` entity).
4. **GlobalExceptionHandler**:
   - Bắt và xử lý `MethodArgumentNotValidException`, `ConstraintViolationException`, và lỗi AI trả sai định dạng JSON mà không làm crash ứng dụng.

## Hướng dẫn chạy ứng dụng

### 1. Chuẩn bị Cơ sở dữ liệu MySQL
Tạo database `travelease_db` trong MySQL:
```sql
CREATE DATABASE IF NOT EXISTS travelease_db;
```

### 2. Chạy ứng dụng theo Profile

#### Profile Local (Dùng Ollama local)
```bash
./gradlew bootRun --args='--spring.profiles.active=local'
```

#### Profile Cloud (OpenRouter / Gemini)
Set API Key và khởi chạy:
```bash
# Windows PowerShell
$env:OPENAI_API_KEY="sk-or-v1-your-openrouter-key"
.\gradlew.bat bootRun --args='--spring.profiles.active=cloud'
```

HOẶC profile Gemini:
```bash
$env:GEMINI_API_KEY="AIzaSy..."
.\gradlew.bat bootRun --args='--spring.profiles.active=gemini'
```

## Endpoint API

### POST `/api/booking/extract`

**Request Body:**
```json
{
  "message": "Tôi muốn đặt phòng Deluxe tại Đà Nẵng cho 2 người lớn, nhận phòng 20/09/2026, trả phòng 23/09/2026, ngân sách khoảng 3 triệu/đêm"
}
```

**Response thành công (HTTP 200 OK):**
```json
{
  "success": true,
  "message": "Trích xuất thông tin và lưu đặt phòng thành công!",
  "data": {
    "extractedRequest": {
      "location": "Đà Nẵng",
      "roomType": "Deluxe",
      "numberOfGuests": 2,
      "checkInDate": "2026-09-20",
      "checkOutDate": "2026-09-23",
      "budget": 3000000
    },
    "savedBooking": {
      "id": 1,
      "location": "Đà Nẵng",
      "roomType": "Deluxe",
      "numberOfGuests": 2,
      "checkInDate": "2026-09-20",
      "checkOutDate": "2026-09-23",
      "budget": 3000000,
      "createdAt": "2026-08-17T22:59:00"
    }
  },
  "timestamp": "2026-08-17T23:00:00"
}
```

**Response lỗi Validate / AI Format Error (HTTP 400 Bad Request):**
```json
{
  "success": false,
  "message": "Dữ liệu trích xuất từ AI không thỏa mãn các ràng buộc validate!",
  "errors": {
    "processAndSaveBooking.dto.checkInDate": "Ngày nhận phòng phải ở thời điểm hiện tại hoặc tương lai",
    "processAndSaveBooking.dto.numberOfGuests": "Số lượng khách phải lớn hơn hoặc bằng 1"
  },
  "timestamp": "2026-08-17T23:00:00"
}
```
