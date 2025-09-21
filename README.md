# SkillSwap Backend

SkillSwap Backend is the core server powering the SkillSwap platform, where users connect to exchange skills, collaborate, and learn. This service provides RESTful APIs for managing users, skills, and swap requests, and is built for reliability, scalability, and easy integration with the SkillSwap frontend.

---

## 🚀 Features

- **User Management:** Register and manage user profiles and associated skills.
- **Skill Catalog:** CRUD operations for skills and categories.
- **Skill Swap Requests:** Create, update, and track swap requests between users.
- **Request Validation:** Ensures users can only offer/request skills they own.
- **Status Tracking:** Swap requests move through Pending, Accepted, Rejected, and Completed statuses.
- **Health Endpoints:** Quickly check server status for monitoring.

---

## 🖥️ Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **Database:** (Configured via Spring Data JPA; use your preferred SQL database)
- **Build Tool:** Maven
- **Containerization:** Docker (see [`Dockerfile`](Dockerfile))
- **Deployment:** Compatible with Docker Compose, Render, etc.

---

## 📦 Getting Started

### Prerequisites

- Java 21+
- Maven
- Docker (optional)

### Setup & Run

#### 1. Clone the repository

```bash
git clone https://github.com/as1fx/skillswap_backend.git
cd skillswap_backend
```

#### 2. Build the project

```bash
mvn clean package -DskipTests
```

#### 3. Run locally

```bash
java -jar target/skillswap-backend-0.0.1-SNAPSHOT.jar
```

#### 4. Run with Docker

```bash
docker build -t skillswap-backend .
docker run -p 8080:8080 skillswap-backend
```

---

## ⚙️ API Endpoints

- `GET /` — Returns "Skill Swap Backend is running successfully!"
- `GET /health` — Returns "OK"
- **Skill CRUD:** `/api/skills`
- **User CRUD:** `/api/users`
- **Swap Requests:** `/api/swap-requests`

See your Spring Boot config for full endpoint documentation.

---

## 🗂️ Project Structure

```
skillswap_backend/
├── src/
│   ├── main/
│   │   ├── java/com/nax/skillswap_backend/
│   │   │   ├── controller/   # REST endpoints
│   │   │   ├── service/      # Business logic
│   │   │   ├── model/        # JPA entities
│   │   │   └── dto/          # Data Transfer Objects
│   ├── test/
├── Dockerfile
├── pom.xml
└── README.md
```

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repo
2. Create a feature branch
3. Commit your changes
4. Open a Pull Request

---


## 🌍 About SkillSwap

SkillSwap is a platform for sharing knowledge and skills between individuals. The backend powers secure, reliable, and scalable operations for the SkillSwap application.

---

## 📬 Contact & Support

- [Issues](https://github.com/as1fx/skillswap_backend/issues)
- [Email](mailto:asifreja74@gmail.com)

---

Happy swapping!
