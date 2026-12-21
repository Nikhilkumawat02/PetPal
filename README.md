# 🐾 PetPal - Virtual Pet Care Application

PetPal is a full-stack virtual pet care web application
where users can adopt, nurture, play with and customize
their virtual pets.

## ✨ Features

- User registration and login
- Adopt a Cat, Dog or Rabbit
- Interactive pet dashboard
- Feed, play, sleep and clean activities
- Hunger, happiness, energy and health tracking
- Automatic pet stats decay
- Coins, XP and leveling system
- Virtual pet shop and inventory
- Pet customization and accessories
- Animated and responsive user interface
- Progressive Web App support
- MySQL database persistence

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Frontend | HTML5, CSS3, JavaScript |
| Backend | Java 21, Spring Boot |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| API | REST API |
| Security | BCrypt, Session Authentication |
| Build Tool | Maven |
| Version Control | Git, GitHub |

## 🗄️ Database Tables

- users
- pets
- shop_items
- inventory
- activities

## 🔐 Security

- BCrypt password hashing
- Session-based authentication
- Pet ownership authorization
- Custom-header CSRF mitigation
- Environment-based database credentials
- HttpOnly session cookies

## 🚀 Installation

### Prerequisites

- Java 21
- MySQL
- Git

### Create Database

```sql
CREATE DATABASE petpal_db
CHARACTER SET utf8mb4;
```

### Configure Database Password

Set the DB_PASSWORD environment variable.

```bash
read -rs "DB_PASSWORD?Enter MySQL password: "
export DB_PASSWORD
echo
```

The above command is for macOS zsh.
The default database username is root.

### Run Application

```bash
./mvnw spring-boot:run
```

Open http://localhost:8082

## 📌 Current Limitations

- Dashboard displays one pet at a time.
- Offline support is limited to cached frontend resources.
- Production security hardening is pending.

## 👨‍💻 Developer

Nikhil Kumawat

## 💜 Project Purpose

Built to demonstrate full-stack Java development,
REST APIs, database management, authentication,
authorization and interactive web development.
