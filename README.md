# User Authentication System

A secure **User Authentication System** built using **Spring Boot** implementing **JWT (JSON Web Token) based authentication and authorization**.
The application follows **Layered Architecture** and secures REST APIs using **Spring Security**.

---

## 🚀 Features

* User **Registration and Login**
* **JWT Token Generation** after successful authentication
* **Token Validation** for protected APIs
* **Spring Security Configuration** for endpoint protection
* **Layered Architecture** (Controller → Service → Repository)
* Secure API communication using **JWT Filter**
* Integration with **MySQL Database**

---

## 🛠️ Tech Stack

* **Java**
* **Spring Boot**
* **Spring Security**
* **JWT (JSON Web Token)**
* **Maven**
* **MySQL**
* **REST APIs**

---

## 📂 Project Architecture

The project follows a **Layered Architecture** for better maintainability and separation of concerns.

```
Controller Layer
        ↓
Service Layer
        ↓
Repository Layer
        ↓
Database (MySQL)
```

### Components

**Controller**

* Handles incoming HTTP requests
* Exposes authentication endpoints such as login and register

**Service**

* Contains business logic
* Processes authentication and user management

**Repository**

* Interacts with the database using JPA

---

## 🔐 Security Implementation

### SecurityConfig

Configures **Spring Security** to:

* Allow public access to authentication endpoints
* Secure other APIs
* Integrate **JWT Filter** in the security chain

### JWT Filter

* Intercepts incoming requests
* Extracts JWT token from request header
* Validates token before allowing access to protected APIs

### JwtUtil

Responsible for:

* **Generating JWT tokens**
* **Validating tokens**
* Extracting **username and claims** from tokens

---

## ⚙️ API Endpoints

### Register User

```
POST /api/auth/register
```

### Login User

```
POST /api/auth/login
```

### Access Protected API

```
GET /api/user/profile
```

Requires a **valid JWT token** in the request header:

```
Authorization: Bearer <token>
```

---

## ▶️ How to Run the Project

1. Clone the repository

```
git clone https://github.com/your-username/user-authentication-system.git
```

2. Navigate to the project folder

```
cd user-authentication-system
```

3. Configure **MySQL database** in `application.properties`

4. Run the project

```
mvn spring-boot:run
```

---

## 📌 Future Improvements

* Refresh Token Implementation
* Role-Based Authorization
* Email Verification
* Docker Deployment

---

## 👨‍💻 Author

**Sathishkumar M**
Java Backend Developer
