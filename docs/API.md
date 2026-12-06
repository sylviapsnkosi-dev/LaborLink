# LaborLink API examples

Base URL for local development: `http://localhost:8080/api`

## Create a worker profile

```http
POST /users
Content-Type: application/json

{
  "fullName": "Example Worker",
  "email": "worker@example.com",
  "phoneNumber": "0000000000",
  "role": "WORKER",
  "location": "Johannesburg"
}
```

## Publish a service

Use the worker profile ID returned by profile creation.

```http
POST /listings
Content-Type: application/json

{
  "workerId": 1,
  "title": "Home cleaning",
  "category": "Cleaning",
  "description": "Home and small-office cleaning services.",
  "startingPrice": 250.00,
  "location": "Johannesburg"
}
```

## Search services

```http
GET /listings?category=Cleaning&location=Johannesburg
```

## Create a hirer profile

Send the same profile fields as above with `"role": "HIRER"`.

## Request a service

```http
POST /job-requests
Content-Type: application/json

{
  "listingId": 1,
  "hirerId": 2,
  "message": "I need help with cleaning a two-bedroom flat."
}
```

## Update request status

Allowed transitions:
- `PENDING` → `ACCEPTED`, `DECLINED` or `CANCELLED`
- `ACCEPTED` → `COMPLETED` or `CANCELLED`

```http
PATCH /job-requests/1/status
Content-Type: application/json

{
  "status": "ACCEPTED"
}
```

## Review a completed job

Only the hirer who created the completed request can submit its review. One review is allowed per job request.

```http
POST /reviews
Content-Type: application/json

{
  "jobRequestId": 1,
  "hirerId": 2,
  "rating": 5,
  "comment": "Good communication and quality work."
}
```

## Prototype limitation

These examples describe the current development API. It does not yet authenticate the caller or enforce ownership using a verified login session. Do not expose these write endpoints to real users until authentication and authorization are implemented.
