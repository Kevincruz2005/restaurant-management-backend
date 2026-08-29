# Restaurant Management Backend API

A complete Spring Boot 4.1.1 + Java 25 backend for the Phase 1 Restaurant Management task, utilizing stateless JWT authentication and a MySQL database deployed on Azure.

## Tech Stack
- **Language**: Java 25
- **Framework**: Spring Boot 4.1.1
- **Database**: Azure Database for MySQL Flexible Server
- **Security**: Spring Security 7 (CSRF disabled) with JSON Web Tokens (jjwt 0.13.0)
- **Deployment**: Azure App Service (Linux Java SE)
- **Utilities**: Lombok, Spring Data JPA

## Setup & Configuration
This project is configured via environment variables and should not contain hardcoded credentials.

### Azure Deployment (App Settings)
The following environment variables must be configured on the Azure App Service:
- `SPRING_DATASOURCE_URL`: The JDBC URL for the MySQL database
- `SPRING_DATASOURCE_USERNAME`: The database user
- `SPRING_DATASOURCE_PASSWORD`: The database password
- `JWT_SECRET`: A secure 48-character Base64 encoded secret for signing tokens
- `ADMIN_SEED_PASSWORD`: The strong password used to seed the initial admin account

### Initial Admin Setup
The system uses a `CommandLineRunner` to automatically seed an initial admin account if one doesn't exist:
- **Email**: `admin@restaurant.com`
- **Password**: Read strictly from the `ADMIN_SEED_PASSWORD` environment variable. It rotates automatically on startup if the variable is updated.

## API Endpoints

### Public Endpoints (No Auth Required)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/signup` | Register a new customer |
| POST | `/login` | Authenticate and receive a JWT token |
| GET | `/menu` | View the menu. Supports `?category=STARTER` and `?search=chicken` |

### Customer Endpoints (Auth Required)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/order` | Place an order. Pass `[{"foodId":1, "quantity":2}]` in body |
| GET | `/my-orders` | View the authenticated user's order history |

### Admin Endpoints (Auth + ROLE_ADMIN Required)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/menu` | Add a new menu item |
| PUT | `/menu/{id}` | Update an existing menu item |
| DELETE | `/menu/{id}` | Delete a menu item |
| GET | `/orders` | View all orders |
| PUT | `/order/{id}/status` | Update an order status (`PENDING`, `PREPARING`, `OUT_FOR_DELIVERY`, `DELIVERED`) |
