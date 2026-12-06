# LaborLink

LaborLink is a full-stack service marketplace concept connecting people who need work done (hirers) with local workers who offer services.

## Current MVP features

- Create a worker or hirer profile
- Publish worker service listings
- Browse services and filter by category and location
- Submit a job request to a worker
- Track job request status (pending, accepted, declined, completed or cancelled)
- Submit a rating and review after a job is completed

## Technology stack

### Frontend
- React
- React Router
- Tailwind CSS
- Axios
- Vite

### Backend
- Java 21
- Spring Boot 4.0.7
- Spring WebMVC
- Spring Data JPA
- Hibernate
- Jakarta Validation

### Database
- PostgreSQL
- Neon (cloud-hosted PostgreSQL)

### Build
- Maven

## Repository structure

- `frontend/` — React application
- `backend/` — Spring Boot REST API

## Run locally

### 1. Database

Create a PostgreSQL database named `laborlink`, or use a Neon PostgreSQL database. Configure the backend environment variables before starting the API.

### 2. Backend

Requirements: Java 21 and Maven.

```bash
cd backend
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

Backend environment variables:

| Variable | Purpose |
| --- | --- |
| `DATABASE_URL` | JDBC PostgreSQL connection URL |
| `DATABASE_USERNAME` | Database username |
| `DATABASE_PASSWORD` | Database password |
| `CORS_ALLOWED_ORIGINS` | Allowed frontend origin |
| `PORT` | Server port (defaults to 8080) |

### 3. Frontend

Requirements: Node.js and npm.

```bash
cd frontend
npm install
npm run dev
```

The frontend runs at `http://localhost:5173`.

Set `VITE_API_URL` if the backend is not running at `http://localhost:8080/api`.

## API overview

| Method | Endpoint | Purpose |
| --- | --- | --- |
| POST | `/api/users` | Create a worker or hirer profile |
| GET | `/api/users/{id}` | Get a user profile |
| GET | `/api/listings` | Browse services; optional `category` and `location` filters |
| GET | `/api/listings/{id}` | Get one active service listing |
| POST | `/api/listings` | Publish a worker service |
| POST | `/api/job-requests` | Request a service |
| GET | `/api/job-requests/hirer/{hirerId}` | View requests made by a hirer |
| GET | `/api/job-requests/worker/{workerId}` | View requests for a worker |
| PATCH | `/api/job-requests/{id}/status` | Update a request status |
| POST | `/api/reviews` | Review a completed job |
| GET | `/api/reviews/worker/{workerId}` | View a worker's reviews |

## Important development note

This is an early functional prototype. Authentication, authorization, identity verification, secure account sessions, production error handling and deployment hardening still need to be implemented before the application is used with real users or personal information. The current profile flow is for development/demo use only. Do not put real personal data into a public deployment yet.
