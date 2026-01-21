# URL Shortener
A robust, production-ready REST API built with **Spring Boot 3** and **Java 21**. This service converts long URLs into compact, shareable short codes using the Base62 algorithm. It features strict input validation, global error handling, and automated API documentation via Swagger UI.

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.1-green?style=for-the-badge&logo=spring)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge&logo=swagger)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

***

## 📋 Table of Contents
- [Key Features](#-key-features)
- [System Architecture](#-system-architecture)
- [Tech Stack](#-tech-stack)
- [API Documentation](#-api-documentation)
- [How It Works (Logic)](#-how-it-works-logic)
- [Error Handling Strategy](#-error-handling-strategy)
- [Getting Started](#-getting-started)

---

## ✨ Key Features

* **URL Shortening:** Converts long URLs into unique 7-character alphanumeric codes.
* **High Performance:** Powered by an in-memory **H2 Database** for rapid prototyping (easily switchable to MySQL/PostgreSQL).
* **Security Guard:** Implements strict **Regex Validation** (`^[a-zA-Z0-9]+$`) to prevent XSS and injection attacks via the URL path.
* **Smart Validation:** Uses **Java Bean Validation** (`@NotBlank`, `@URL`) to ensure data integrity before it reaches the service layer.
* **Global Error Handling:** Centralized `@ControllerAdvice` provides clean, JSON-based error messages (No "Whitelabel Error" pages).
* **Auto-Documentation:** Integrated **Swagger UI** allows for interactive API testing directly in the browser.

***
## 🏗 System Architecture

The application follows a clean **Controller-Service-Repository** pattern to ensure separation of concerns.

```mermaid
graph LR
    User((User)) -->|POST /shorten| Controller
    User -->|GET /{code}| Controller
    Controller -->|Validate @Valid| DTO[Data Transfer Object]
    Controller -->|Process| Service
    Service -->|Base62 Encode/Decode| Logic
    Service -->|Save/Find| Repository
    Repository -->|Persist| Database[(H2 Database)]
```
***
## 🛠 Tech StackCore: 
* Java 21, Spring Boot 3.4.1
* Web: Spring Web MVC (Tomcat)
* Database: H2 (In-Memory) + Spring Data JPA
* Documentation: SpringDoc OpenAPI 2.8.3 (Swagger UI)
* Tools: Maven, Lombok
* Validation: Hibernate Validator

***
## 🔌 API Documentation
Once the application is running, 
access the interactive Swagger UI at:👉 http://localhost:8080/swagger-ui/index.html1. 

### 1. Shorten a URL

**Endpoint:** `POST /api/v1/shorten`

**Request Body:** 
 
```json
{
  "longUrl": "https://mvnrepository.com/"
}
```
**Success Response (200 OK):**
```text 
http://localhost:8080/api/v1/a1b2C
```

**Validation Error (400 Bad Request):**
```json
{
    "longUrl": "URL cannot be empty"
}
```

### 2. Redirect to Original URL

**Endpoint:** `GET /api/v1/{shortCode}`
* **Behavior:** Redirects the browser (302 Found) to the original longUrl.
* **Example:** http://localhost:8080/api/v1/a1b2C🧠 
* 
***
## How It Works (Logic)
**The Base62 Algorithm**
Instead of using random strings (which can collide), we use a mathematical approach:
1. **Database ID:** Every URL gets a unique auto-incrementing ID (e.g., ID 1000).
2. **Conversion:** We convert that base-10 number into a base-62 string using characters 0-9, a-z, and A-Z.
    * **Example:** ID 1000 -> Short Code g8.
3. **Result:** This ensures every short code is mathematically unique and reversible.

***
## 🛡 Error Handling Strategy

The API implements a **Global Exception Handler** (`@ControllerAdvice`) to catch errors across the entire application and return consistent JSON responses.

| Scenario                  | HTTP Status       | Response Example |
|---------------------------|-------------------|------------------|
| Short Code Not Found       | 404 Not Found      | `{ "error": "Not Found", "message": "Short code not found: potato" }` |
| Invalid Characters ($/_)   | 400 Bad Request    | `{ "error": "Bad Request", "message": "Invalid short code format..." }` |
| Empty/Null Input           | 400 Bad Request    | `{ "longUrl": "must not be blank" }` |

***
## 🚀 Getting Started
**Prerequisites**
* Java 21 SDK
* Maven

**Installation**

1. **Clone the repository** 
```Bash
git clone https://github.com/BharathChallagulla/UrlShortener.git
cd url-shortener
```

2. **Build the project**
```Bash
mvn clean install
```

3. **Run the application**
```Bash
mvn spring-boot:run
```

4. **Test it!** Open your browser to http://localhost:8080/swagger-ui/index.html to see the API in action.
***
## 🔮 Future Roadmap
* [ ] **Analytics Dashboard:** Track click counts and referrer data.
* [ ] **Custom Aliases:** Allow users to choose their own custom short codes (e.g., /my-link).
* [ ] **Link Expiry:** Automatically delete links after 24 hours.
* [ ] **Docker Support:** Containerize the application for easy deployment.