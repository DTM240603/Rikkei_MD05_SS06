# Account Service – Spring Boot + PostgreSQL với Docker Compose

## Cấu trúc
- `src/` – Spring Boot (Gradle, Web + Data JPA + Validation + PostgreSQL), cấu hình `application.yml`
- `Dockerfile` – multi-stage build (Gradle build -> JRE runtime)
- `docker-compose.yml` – 2 services:
  - `core-db`: PostgreSQL, DB `banking_db`, port `5432:5432`
  - `account-service`: build từ Dockerfile, kết nối `jdbc:postgresql://core-db:5432/banking_db`, port `8080:8080`

## Chạy
```bash
docker compose up -d --build
docker logs account-service
```

## API
| Method | URL | Mô tả |
|---|---|---|
| POST | `/api/accounts` | Tạo tài khoản mới |
| GET | `/api/accounts` | Danh sách tài khoản |
| GET | `/api/accounts/{id}` | Tài khoản theo id |
| GET | `/api/accounts/number/{accountNumber}` | Tài khoản theo số tài khoản |

Body tạo tài khoản:
```json
{
  "ownerName": "Nguyen Van A",
  "email": "vana@example.com",
  "phoneNumber": "0912345678",
  "initialBalance": 5000000
}
```
Số tài khoản (12 chữ số, đầu `9704`) được hệ thống tự sinh. Dữ liệu lưu ở bảng `accounts` trong `banking_db`.

## Kết nối DBeaver
Host `localhost`, port `5432`, database `banking_db`, user `postgres`, password `postgres`.

> Lưu ý: nếu máy đã cài PostgreSQL chiếm cổng 5432, cần tạm dừng service đó trước khi chạy.
