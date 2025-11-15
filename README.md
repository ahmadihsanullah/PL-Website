PL-Website – Football Stats Service

A Spring Boot application for managing and displaying Premier League football statistics, fully containerized using Docker & Docker Compose.

🚀 Features

REST API built with Spring Boot

Database powered by PostgreSQL 15

Automatic schema generation using Spring Data JPA

Easy setup using Docker Compose

Clean and modular backend structure (Controller → Service → Repository)

📝 API Endpoints (contoh)
```
Method	Endpoint	Description
GET	/api/v1/players	Get all players
POST	/api/v1/players	Add new player
PUT	/api/v1/players/{id}	Update player
DELETE	/api/v1/players/{id}	Delete player
```

📚 Tech Stack

Java 21

Spring Boot 3.x

PostgreSQL 15

Docker & Docker Compose

Maven