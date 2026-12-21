# Volunteer Shift Hub

Spring Boot REST API for organizer profiles and their volunteer shift listings.
Each shift has a required JPA relationship to an existing organizer. Causes and
shift tags are stored as relational element collections, and organizer contact
emails are unique.

## Run locally

The default connection expects PostgreSQL at `localhost:5432`, with database
`volunteer_shift_hub` and credentials `postgres` / `postgres`. Override these
settings with `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`.
Hibernate updates the schema on startup (`spring.jpa.hibernate.ddl-auto=update`).

```sh
./mvnw spring-boot:run
```

## API

All request bodies are JSON. Create and update requests are validated: required
text fields cannot be blank, email addresses must be valid, and shift organizer
IDs must be positive. Responses use DTOs and do not expose JPA entity graphs.

| Method | Path | Description |
| --- | --- | --- |
| POST | `/api/organizers` | Create an organizer profile |
| GET | `/api/organizers` | List profiles; optional `?cause=environment` filter |
| GET | `/api/organizers/{organizerId}` | Get one profile |
| PUT | `/api/organizers/{organizerId}` | Replace profile fields |
| DELETE | `/api/organizers/{organizerId}` | Delete a profile and its shifts |
| POST | `/api/shifts` | Create a shift with an existing `organizerId` |
| GET | `/api/shifts` | List shifts; optional `?tag=cleanup` filter |
| GET | `/api/shifts/{shiftId}` | Get one shift |
| PUT | `/api/shifts/{shiftId}` | Replace shift fields and owner |
| DELETE | `/api/shifts/{shiftId}` | Delete a shift |
| GET | `/api/shifts/organizer/{organizerId}` | List an organizer's shifts |
| GET | `/api/shifts/organizer/{organizerId}/{shiftId}` | Get a shift through its owner |

## Sample flow

Create the organizer:

```sh
curl -X POST http://localhost:8080/api/organizers \
  -H 'Content-Type: application/json' \
  -d '{"organizationName":"River Cleanup Collective","contactEmail":"river-team@example.test","mission":"Organizes riverside cleanups","causes":["environment"]}'
```

Use the returned organizer `id` to create a listing:

```sh
curl -X POST http://localhost:8080/api/shifts \
  -H 'Content-Type: application/json' \
  -d '{"title":"Riverside sorting shift","description":"Saturday 09:00 at the east entrance","causeTags":["cleanup"],"organizerId":1}'
```

Search by tag and retrieve the shift under its organizer:

```sh
curl 'http://localhost:8080/api/shifts?tag=cleanup'
curl 'http://localhost:8080/api/shifts/organizer/1/1'
```

Authentication, pagination, global error handling, event publishing, capacity,
sign-ups, and cancellations are outside this lab's scope.
