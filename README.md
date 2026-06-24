<div align="center">

# Job Hunter

**A full-stack recruitment platform for job discovery, company browsing, resume submission, and admin-side hiring management.**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-18.2-61DAFB?style=for-the-badge&logo=react&logoColor=222)
![Vite](https://img.shields.io/badge/Vite-4.2-646CFF?style=for-the-badge&logo=vite&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/Auth-JWT-111827?style=for-the-badge&logo=jsonwebtokens&logoColor=white)

</div>

---

## 🚀 Introduction

Job Hunter is a production-style recruitment web application built with a Spring Boot REST API and a React/Vite frontend. It supports two main experiences:

- **Candidate portal** for browsing companies, searching job openings, viewing job details, registering/login, uploading resumes, and tracking applications.
- **Admin dashboard** for managing users, companies, jobs, skills, resumes, roles, and permissions.

The backend is designed around RESTful APIs, JWT-based stateless authentication, refresh token handling, role-based access control, OpenAPI documentation, file storage, email configuration, pagination, and dynamic filtering with Spring Filter.

## ✨ Features

- 🔐 **Authentication & authorization**
  - Login, register, logout, account fetching, and refresh token flow.
  - JWT access tokens with Spring Security OAuth2 Resource Server.
  - BCrypt password hashing.
  - Role/permission based access control using `roles`, `permissions`, and `permission_role`.

- 💼 **Job management**
  - Create, update, delete, and list jobs.
  - Job details include company, location, salary, quantity, level, active state, dates, rich description, and required skills.
  - Candidate-facing job list and job detail pages.

- 🏢 **Company management**
  - Admin CRUD for companies.
  - Public company listing and company detail pages.
  - Company logo upload support through the file module.

- 📄 **Resume workflow**
  - Candidate resume upload.
  - Resume creation linked to a user and a job.
  - Resume status management with states such as `PENDING`.
  - User-specific resume lookup via `/api/v1/resumes/by-user`.

- 🧩 **Admin modules**
  - Dashboard route.
  - User, company, job, skill, resume, role, and permission management.
  - Protected admin routes in React.

- 🔎 **Pagination & filtering**
  - Spring Data pagination with one-indexed page parameters.
  - Dynamic query filtering via `com.turkraft.springfilter`.

- 📦 **File storage**
  - Multipart upload up to `50MB`.
  - Static file serving through `/storage/**`.
  - Separate upload folders for company assets, resumes, and other files.

- 📚 **API documentation**
  - OpenAPI/Swagger UI configured with Bearer Authentication.
  - API docs available from the backend at `/v3/api-docs` and `/swagger-ui/index.html`.

## 🛠 Tech Stack

| Layer | Technology | Purpose |
| --- | --- | --- |
| Frontend | React 18, TypeScript, Vite | SPA client and admin dashboard |
| UI | Ant Design, Ant Design Pro Components, SCSS Modules | Forms, tables, layouts, modals, admin UI |
| State Management | Redux Toolkit, React Redux | Auth state, domain slices, async data flow |
| HTTP Client | Axios | API communication with token interceptors |
| Backend | Java 17, Spring Boot 3.2.4 | REST API and application runtime |
| Security | Spring Security, OAuth2 Resource Server, JWT, BCrypt | Authentication and authorization |
| Persistence | Spring Data JPA, Hibernate, MySQL | Relational data storage |
| Filtering | Spring Filter JPA | Dynamic API filtering |
| Documentation | Springdoc OpenAPI | Swagger UI and API schema |
| Email | Spring Boot Mail, Thymeleaf | Email sending and HTML template rendering |
| Build Tools | Gradle Kotlin DSL, npm | Backend and frontend builds |

## 📂 Project Structure

```text
job-hunter/
├── backend/
│   ├── src/main/java/edu/iuh/jobhunter/
│   │   ├── config/              # Security, CORS, OpenAPI, interceptors, static resources
│   │   ├── controller/          # REST API controllers
│   │   ├── domain/              # JPA entities and request/response DTOs
│   │   ├── repository/          # Spring Data repositories
│   │   ├── service/             # Business logic
│   │   └── util/                # Response wrapper, security helpers, exceptions, enums
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── templates/job.html   # Email template
│   ├── scripts/                 # SQL dump/reset scripts
│   └── build.gradle.kts
├── frontend/
│   ├── src/
│   │   ├── components/          # Client/admin/shared UI components
│   │   ├── config/              # Axios, API calls, permissions, utilities
│   │   ├── pages/               # Auth, client, and admin pages
│   │   ├── redux/               # Store, hooks, domain slices
│   │   ├── styles/              # SCSS modules
│   │   └── types/               # Backend response and file typings
│   ├── .env.development
│   └── package.json
├── upload/                      # Local uploaded files served by backend
└── README.md
```

## ⚙️ Installation

### Prerequisites

- Java 17
- MySQL 8.x
- Node.js 18+ and npm
- Gradle installed locally, or Git Bash/WSL to use the included Unix Gradle wrapper

### 1. Clone the repository

```bash
git clone https://github.com/NguyenTanNghi/job-hunter-java.git
cd job-hunter-java
```

### 2. Configure the backend

Update `backend/src/main/resources/application.properties` for your local machine:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobhunter?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh
spring.datasource.username=root
spring.datasource.password=your_mysql_password

king.jwt.base64-secret=your_base64_secret
king.upload-file.base-uri=file:///absolute/path/to/job-hunter/upload/

spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

Generate a JWT secret if needed:

```bash
openssl rand -base64 64
```

The application can initialize the first admin account automatically through `DatabaseInitializer`:

```text
Email:    admin@gmail.com
Password: 123456
Role:     SUPER_ADMIN
```

Optional sample data is available in:

```text
backend/scripts/script_data.sql
backend/scripts/script_reset.sql
```

### 3. Configure the frontend

The development environment is already defined in `frontend/.env.development`:

```env
NODE_ENV=development
PORT=3000
VITE_BACKEND_URL=http://localhost:8080
VITE_ACL_ENABLE=true
```

Install dependencies:

```bash
cd frontend
npm install
```

## ▶️ Usage

### Run the backend

From the `backend` directory:

```bash
cd backend
./gradlew bootRun
```

On Windows without Git Bash/WSL, use a local Gradle installation:

```bash
cd backend
gradle bootRun
```

Backend URLs:

```text
API:        http://localhost:8080
Swagger:    http://localhost:8080/swagger-ui/index.html
OpenAPI:    http://localhost:8080/v3/api-docs
Storage:    http://localhost:8080/storage/{folder}/{fileName}
```

### Run the frontend

From the `frontend` directory:

```bash
cd frontend
npm run dev
```

Frontend URL:

```text
http://localhost:3000
```

Build the frontend for production:

```bash
npm run build
```

Preview the production build:

```bash
npm run preview
```

## 🔌 API

Base URL:

```text
http://localhost:8080/api/v1
```

| Module | Method | Endpoint | Description | Auth |
| --- | --- | --- | --- | --- |
| Auth | `POST` | `/auth/register` | Register a new user | Public |
| Auth | `POST` | `/auth/login` | Login and receive access token | Public |
| Auth | `GET` | `/auth/account` | Fetch current account | Bearer JWT |
| Auth | `GET` | `/auth/refresh` | Refresh access token | Cookie/refresh token |
| Auth | `POST` | `/auth/logout` | Logout current user | Bearer JWT |
| Companies | `GET` | `/companies` | List companies with pagination/filtering | Public |
| Companies | `GET` | `/companies/{id}` | Get company detail | Public |
| Companies | `POST` | `/companies` | Create company | Permission-based |
| Companies | `PUT` | `/companies` | Update company | Permission-based |
| Companies | `DELETE` | `/companies/{id}` | Delete company | Permission-based |
| Jobs | `GET` | `/jobs` | List jobs with pagination/filtering | Public |
| Jobs | `GET` | `/jobs/{id}` | Get job detail | Public |
| Jobs | `POST` | `/jobs` | Create job | Permission-based |
| Jobs | `PUT` | `/jobs` | Update job | Permission-based |
| Jobs | `DELETE` | `/jobs/{id}` | Delete job | Permission-based |
| Skills | `GET` | `/skills` | List skills | Public |
| Skills | `POST` | `/skills` | Create skill | Bearer JWT |
| Users | `GET` | `/users` | List users | Permission-based |
| Users | `POST` | `/users` | Create user | Permission-based |
| Resumes | `POST` | `/resumes` | Submit a resume for a job | Bearer JWT |
| Resumes | `POST` | `/resumes/by-user` | Get resumes for current user | Bearer JWT |
| Roles | `GET` | `/roles` | List roles | Permission-based |
| Permissions | `GET` | `/permissions` | List permissions | Permission-based |
| Files | `POST` | `/files` | Upload a single file | Bearer JWT |
| Files | `GET` | `/files` | Download a file | Bearer JWT |
| Subscribers | `POST` | `/subscribers` | Create subscriber by skills | Bearer JWT |

Example authenticated request:

```bash
curl -H "Authorization: Bearer <access_token>" \
  "http://localhost:8080/api/v1/auth/account"
```

Example paginated/filter request:

```bash
curl "http://localhost:8080/api/v1/jobs?page=1&size=10&filter=name~'Java'"
```

## 🧱 Architecture

```mermaid
flowchart LR
    Browser[React + Vite SPA] --> Axios[Axios API Layer]
    Axios --> API[Spring Boot REST API]
    API --> Security[Spring Security + JWT]
    Security --> Permission[Permission Interceptor]
    API --> Service[Service Layer]
    Service --> Repository[Spring Data JPA]
    Repository --> DB[(MySQL)]
    API --> Storage[Local File Storage]
    API --> Mail[Spring Mail + Thymeleaf]
    API --> Docs[OpenAPI / Swagger UI]
```

Backend package flow:

```text
Controller -> Service -> Repository -> Domain Entity -> MySQL
```

Frontend flow:

```text
Page -> Component -> Redux Slice / API Client -> Axios Interceptor -> Backend API
```

Key design decisions in the current codebase:

- `SecurityConfiguration` keeps the API stateless and protects private endpoints with JWT.
- `PermissionInterceptor` validates the current user's role permissions against the requested API path and HTTP method.
- `DatabaseInitializer` seeds default permissions, `SUPER_ADMIN`, and an admin account when the database is empty.
- `axios-customize.ts` injects the access token and handles token refresh with `async-mutex` to avoid duplicate refresh calls.
- `StaticResourcesWebConfiguration` exposes uploaded files via `/storage/**`.

## 🧪 Future Improvements

- 🐳 Add Docker Compose for MySQL, backend, and frontend.
- 🔒 Move secrets and database credentials out of `application.properties` into environment variables.
- ✅ Expand backend tests for controllers, services, security rules, and permission checks.
- 🧭 Add frontend E2E tests for login, job application, and admin CRUD flows.
- 🚀 Add CI/CD workflow for linting, testing, building, and deployment.
- 📊 Improve dashboard analytics with charts for jobs, companies, resumes, and application statuses.
- 📧 Complete scheduled job recommendation emails for subscribers based on selected skills.
- 🌐 Add deployment-ready profiles for development, staging, and production.


<div align="center">

Built as a full-stack Java + React portfolio project for real-world recruitment workflows.

</div>
