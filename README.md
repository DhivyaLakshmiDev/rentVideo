# RentVideo - Online Video Rental System

## Tech Stack
- Java 21
- Spring Boot 4.1.0
- Spring Security (Basic Auth)
- Spring Data JPA
- MySQL
- Maven

## Features
- User Registration with BCrypt password hashing
- Role based access control (ADMIN, CUSTOMER)
- Video Management (CRUD)
- 404 Not Found for invalid video
- 409 Conflict for duplicate email
- 403 Forbidden for unauthorized access

## API Endpoints
| Method | URL | Access |
|--------|-----|--------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET | /api/videos | Authenticated |
| POST | /api/videos | ADMIN only |
| PUT | /api/videos/{id} | ADMIN only |
| DELETE | /api/videos/{id} | ADMIN only |
