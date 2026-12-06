# Account Service – Spring Boot + PostgreSQL với Docker Compose

## Cấu trúc
- `src/` – Spring Boot (Gradle, Web + Data JPA + Validation + PostgreSQL), cấu hình `application.yml`
- `Dockerfile` – multi-stage build (Gradle build -> JRE runtime)
- `docker-compose.yml` – 2 services:
  - `core-db`: PostgreSQL, DB `banking_db`, **không** mở port ra host, dữ liệu lưu ở named volume `pg-data`
  - `account-service`: build từ Dockerfile, kết nối `jdbc:postgresql://core-db:5432/banking_db`, port `8080:8080`

- Cả 2 service nằm trong custom network `banking-network`; `account-service` gọi DB qua tên `core-db`.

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

## Kiểm tra dữ liệu bền vững
```bash
docker compose down     # xóa container + network, volume pg-data vẫn còn
docker compose up -d
curl http://localhost:8080/api/accounts   # dữ liệu vẫn còn
```
Chỉ `docker compose down -v` mới xóa volume (mất dữ liệu).

## Truy cập database
Port 5432 không mở ra host nên DBeaver/psql trên máy host không kết nối được. Muốn xem dữ liệu:
```bash
docker exec -it core-db psql -U postgres -d banking_db -c "SELECT * FROM accounts;"
```

