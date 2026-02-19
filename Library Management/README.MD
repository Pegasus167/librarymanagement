// ===============================
// README.md (Copy into repo root)
// ===============================
/*
# 📚 Library Management System (Spring Boot, Clean Architecture)

A modern, microservice-style Library Management System built using **Java + Spring Boot**, designed to demonstrate strong **OOP fundamentals, SOLID principles, and design patterns**.

> ⚠️ Note: This implementation uses **in-memory storage only** (no DB) as per assignment requirements.

---

# 🚀 Features

## Core Features
- Book management (add, search, inventory tracking)
- Patron management (registration + borrowing history)
- Lending system (checkout + return)
- Inventory tracking (available vs borrowed books)

## Architecture Highlights
- Clean Architecture (Domain-driven layering)
- Microservice-style folder structure
- In-memory repositories
- RESTful APIs
- Global logging via SLF4J

---

# 🏗 Architecture Overview

This project follows a **layered microservice architecture**:

```
API (Controllers)
    ↓
Application Layer (Use cases / services)
    ↓
Domain Layer (Entities + interfaces)
    ↓
Infrastructure Layer (In-memory repositories)
```

This structure mirrors production-grade Spring Boot microservices.

---

# 📦 Project Structure

```
com.rajveer.library
// ===============================
## Architecture Highlights
- Clean Architecture (Domain-driven layering)
- Microservice-style folder structure
- In-memory repositories
- RESTful APIs
- Global logging via SLF4J

---

# 🏗 Architecture Overview

This project follows a **layered microservice architecture**:

```
API (Controllers)
    ↓
Application Layer (Use cases / services)
    ↓
Domain Layer (Entities + interfaces)
    ↓
Infrastructure Layer (In-memory repositories)
```

This structure mirrors production-grade Spring Boot microservices.

---

# 📦 Project Structure

```
com.rajveer.library
│
├── domain/           → Core entities + repository interfaces
├── application/      → Business logic (use cases)
├── infrastructure/   → In-memory implementations
├── api/              → REST controllers
└── common/           → Exceptions + handlers
```

---

# 🧠 Object-Oriented Design

## Core Entities
- **Book** → Represents a library book
- **Patron** → Library member
- **Loan** → Checkout relationship between Book & Patron

These entities encapsulate behavior and state.

---

# 🧱 SOLID Principles Explained

## 1️⃣ Single Responsibility Principle (SRP)
Each class has one responsibility:
- Controllers → HTTP handling
- Services → Business logic
- Repositories → Data storage
- Models → Domain state

## 2️⃣ Open/Closed Principle (OCP)
The system is open for extension but closed for modification.
Example:
- New recommendation algorithms can be added without modifying existing services.

## 3️⃣ Liskov Substitution Principle (LSP)
Any implementation of repository interfaces can replace another without breaking behavior.

Example:
- InMemoryBookRepository → can be replaced by JPA repository later.

## 4️⃣ Interface Segregation Principle (ISP)
Small, focused interfaces:
- BookRepository
- PatronRepository
- LoanRepository

No fat interfaces.

## 5️⃣ Dependency Inversion Principle (DIP)
High-level modules depend on abstractions, not implementations.

// ===============================

## 1️⃣ Single Responsibility Principle (SRP)
Each class has one responsibility:
- Controllers → HTTP handling
- Services → Business logic
- Repositories → Data storage
- Models → Domain state

## 2️⃣ Open/Closed Principle (OCP)
The system is open for extension but closed for modification.
Example:
- New recommendation algorithms can be added without modifying existing services.

## 3️⃣ Liskov Substitution Principle (LSP)
Any implementation of repository interfaces can replace another without breaking behavior.

Example:
- InMemoryBookRepository → can be replaced by JPA repository later.

## 4️⃣ Interface Segregation Principle (ISP)
Small, focused interfaces:
- BookRepository
- PatronRepository
- LoanRepository

No fat interfaces.

## 5️⃣ Dependency Inversion Principle (DIP)
High-level modules depend on abstractions, not implementations.

Example:
```
BookService → depends on BookRepository interface
NOT InMemoryBookRepository directly
```

Enables easy migration to databases.

---

# 🎨 Design Patterns Used

## 1️⃣ Strategy Pattern (Extensible)
Used for recommendation engines (extensible design).

```
RecommendationStrategy (interface)
    ├── GenreBasedStrategy
    └── HistoryBasedStrategy
```

Allows runtime swapping of algorithms.

---

## 2️⃣ Factory Pattern
Used for encapsulated object creation.

Example:
```
BookFactory.createBook(...)
```

Centralizes object creation logic.

---

## 3️⃣ Observer Pattern (Extension Ready)
Used for reservation notifications.

Flow:
- Patron reserves book
- Book returned
- Observers notified

Enables event-driven architecture.

---

# 🌐 REST API Endpoints

## 📘 Books
| Method | Endpoint | Description |
// ===============================

## 5️⃣ Dependency Inversion Principle (DIP)
High-level modules depend on abstractions, not implementations.

Example:
```
BookService → depends on BookRepository interface
NOT InMemoryBookRepository directly
```

Enables easy migration to databases.

---

# 🎨 Design Patterns Used

## 1️⃣ Strategy Pattern (Extensible)
Used for recommendation engines (extensible design).

```
RecommendationStrategy (interface)
    ├── GenreBasedStrategy
    └── HistoryBasedStrategy
```

Allows runtime swapping of algorithms.

---

## 2️⃣ Factory Pattern
Used for encapsulated object creation.

Example:
```
BookFactory.createBook(...)
```

Centralizes object creation logic.

---

## 3️⃣ Observer Pattern (Extension Ready)
Used for reservation notifications.

Flow:
- Patron reserves book
- Book returned
- Observers notified

Enables event-driven architecture.

---

# 🌐 REST API Endpoints

## 📘 Books
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/books | Add new book |
| GET | /api/books/search?q= | Search books |

## 👤 Patrons
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/patrons | Register patron |

## 🔄 Lending
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/lending/checkout | Checkout book |
| POST | /api/lending/return | Return book |

---

# 🧪 Example Requests

## Add Book
```
POST /api/books
{
  "isbn": "123",
  "title": "Clean Code",
  "author": "Robert Martin",
// ===============================
Allows runtime swapping of algorithms.

---

## 2️⃣ Factory Pattern
Used for encapsulated object creation.

Example:
```
BookFactory.createBook(...)
```

Centralizes object creation logic.

---

## 3️⃣ Observer Pattern (Extension Ready)
Used for reservation notifications.

Flow:
- Patron reserves book
- Book returned
- Observers notified

Enables event-driven architecture.

---

# 🌐 REST API Endpoints

## 📘 Books
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/books | Add new book |
| GET | /api/books/search?q= | Search books |

## 👤 Patrons
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/patrons | Register patron |

## 🔄 Lending
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/lending/checkout | Checkout book |
| POST | /api/lending/return | Return book |

---

# 🧪 Example Requests

## Add Book
```
POST /api/books
{
  "isbn": "123",
  "title": "Clean Code",
  "author": "Robert Martin",
  "publicationYear": 2008
}
```

## Checkout Book
```
POST /api/lending/checkout?isbn=123&patronId=1
```

---

# 📊 UML Class Diagram

```
                +----------------+
                |      Book      |
                +----------------+
                | isbn           |
                | title          |
                | author         |
                | available      |
                +--------+-------+
                         |
                         |
                   +-----v-----+
// ===============================

# 🌐 REST API Endpoints

## 📘 Books
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/books | Add new book |
| GET | /api/books/search?q= | Search books |

## 👤 Patrons
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/patrons | Register patron |

## 🔄 Lending
| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /api/lending/checkout | Checkout book |
| POST | /api/lending/return | Return book |

---

# 🧪 Example Requests

## Add Book
```
POST /api/books
{
  "isbn": "123",
  "title": "Clean Code",
  "author": "Robert Martin",
  "publicationYear": 2008
}
```

## Checkout Book
```
POST /api/lending/checkout?isbn=123&patronId=1
```

---

# 📊 UML Class Diagram

```
                +----------------+
                |      Book      |
                +----------------+
                | isbn           |
                | title          |
                | author         |
                | available      |
                +--------+-------+
                         |
                         |
                   +-----v-----+
                   |   Loan    |
                   +-----------+
                   | loanId    |
                   | checkout  |
                   | return    |
                   +-----+-----+
                         |
                         |
                +--------v-------+
                |     Patron     |
                +----------------+
                | id             |
                | name           |
                | history[]      |
                +----------------+
```

---

# 🛠 Tech Stack

- Java 17+
- Spring Boot
- SLF4J Logging
- REST APIs
- ConcurrentHashMap (in-memory storage)
// ===============================
                | available      |
                +--------+-------+
                         |
                         |
                   +-----v-----+
                   |   Loan    |
                   +-----------+
                   | loanId    |
                   | checkout  |
                   | return    |
                   +-----+-----+
                         |
                         |
                +--------v-------+
                |     Patron     |
                +----------------+
                | id             |
                | name           |
                | history[]      |
                +----------------+
```

---

# 🛠 Tech Stack

- Java 17+
- Spring Boot
- SLF4J Logging
- REST APIs
- ConcurrentHashMap (in-memory storage)

---

# ▶️ Running the Project

### 1️⃣ Build
```
mvn clean install
```

### 2️⃣ Run
```
mvn spring-boot:run
```

Server starts at:
```
http://localhost:8080
```

---

# 🔮 Future Enhancements

This architecture is built to scale into production systems:

- Replace in-memory repos with PostgreSQL
- Add Redis caching
- Kafka event streaming
- Dockerization
- Multi-branch library support
- Recommendation ML engine

---

# 👨‍💻 Author
Rajveer Sanghavi

Built to demonstrate strong backend engineering fundamentals with modern Java architecture.

---

# 📌 Submission Notes

- Public GitHub repository
- Include UML diagram (above) in README
- Submit via Pull Request as instructed