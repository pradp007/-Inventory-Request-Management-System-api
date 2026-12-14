# Inventory Request Management System (FSD-06) — Backend

## Project Overview
A Spring Boot REST API for managing organizational inventory and staff stock fulfillment requests. Enforces JWT authentication, role-based access control (`STAFF` and `ADMIN`), relational database persistence, and strict stock quantity constraints.

## Tech Stack Used
- **Framework:** Java 17, Spring Boot 3.3.5
- **Security:** Spring Security, JJWT (JSON Web Tokens), BCrypt
- **Persistence:** Spring Data JPA, Hibernate, PostgreSQL
- **Validation & Docs:** Jakarta Bean Validation, SpringDoc OpenAPI (Swagger UI)

## User Roles & Permissions
- **STAFF:** Register/login, view real-time inventory stock, submit inventory requests, and view personal request status.
- **ADMIN:** Login, create/update/delete inventory items, view all staff requests, and approve or reject requests.

## API Endpoints
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Public | Register a new user (`STAFF` or `ADMIN`) |
| `POST` | `/api/auth/login` | Public | Authenticate and receive JWT token |
| `GET` | `/api/inventory` | `STAFF`, `ADMIN` | List all inventory items with live stock |
| `GET` | `/api/inventory/{id}` | `STAFF`, `ADMIN` | Get a single inventory item |
| `POST` | `/api/inventory` | `ADMIN` | Add a new inventory item |
| `PUT` | `/api/inventory/{id}` | `ADMIN` | Update an inventory item |
| `DELETE` | `/api/inventory/{id}` | `ADMIN` | Delete an inventory item |
| `POST` | `/api/requests` | `STAFF` | Submit an inventory request (`qty <= availableQuantity`) |
| `GET` | `/api/requests/my` | `STAFF` | View current user's requests |
| `GET` | `/api/requests` | `ADMIN` | View all inventory requests |
| `PATCH` | `/api/requests/{id}/review` | `ADMIN` | Approve (deducts stock) or reject a pending request |

## Database Schema
1. **`users`**: `id` (PK), `name`, `email` (Unique), `password`, `role` (`STAFF` | `ADMIN`)
2. **`inventory_items`**: `id` (PK), `name` (Unique), `category`, `description`, `available_quantity`, `unit`, `version`, `updated_at`
3. **`stock_requests`**: `id` (PK), `item_id` (FK), `requested_by_id` (FK), `requested_quantity`, `purpose`, `status` (`PENDING` | `APPROVED` | `REJECTED`), `admin_remarks`, `reviewed_by_id` (FK), `created_at`, `reviewed_at`

## Steps to Run Locally
1. Create a PostgreSQL database named `inventory_db`.
2. Copy `.env.example` to `.env` or export environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `FRONTEND_URL`).
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open Swagger UI at `http://localhost:8080/swagger-ui.html`.

### Default Seeded Accounts
- **Admin:** `admin@inventory.com` / `Admin@123`
- **Staff:** `staff@inventory.com` / `Staff@123`

## Live Links
- **Live Backend URL:** `<Add your deployed Render/Railway URL here>`
- **Live Frontend URL:** `<Add your deployed Vercel/Netlify URL here>`
