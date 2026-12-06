# LaborLink

LaborLink is a service marketplace that connects people who need work done (hirers) with workers who offer services.

## Planned MVP

- Worker and hirer account registration
- Worker profiles and service listings
- Search and filter services by category and location
- Hirer job requests
- Ratings and reviews
- Basic profile and listing management

## Technology stack

### Frontend
- React
- React Router
- Tailwind CSS
- Axios

### Backend
- Java 21
- Spring Boot 4.0.7
- Spring WebMVC
- Spring Data JPA
- Hibernate
- Jakarta Validation

### Database
- PostgreSQL (Neon)

### Build
- Maven

## Repository layout

- `frontend/` — React application
- `backend/` — Spring Boot REST API

## Local development

Backend:
```bash
cd backend
./mvnw spring-boot:run
```

Frontend:
```bash
cd frontend
npm install
npm run dev
```

Configure the PostgreSQL connection through environment variables before running the backend. Never commit database credentials or API secrets.
