# Bài 1: Chạy Spring Boot service cùng database bằng Docker Compose

## Cấu trúc
- `src/` – ứng dụng Spring Boot (Gradle, Web + Data JPA + PostgreSQL driver, cau hinh application.yml)
- `Dockerfile` – multi-stage build (Gradle build -> JRE runtime)
- `docker-compose.yml` – 2 services:
  - `core-db`: PostgreSQL, tạo DB `banking_db`, port `5432:5432`
  - `banking-app`: build từ Dockerfile, kết nối DB qua biến môi trường
    `SPRING_DATASOURCE_URL=jdbc:postgresql://core-db:5432/banking_db`, port `8080:8080`

## Chạy
```bash
docker compose up -d
docker logs banking-app      # xem log HikariPool-1 - Start completed
curl http://localhost:8080/api/db-check
```

> Lưu ý: nếu máy đã cài PostgreSQL chiếm cổng 5432, cần tạm dừng service đó trước khi chạy.
