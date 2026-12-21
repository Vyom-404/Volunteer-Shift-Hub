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

All request bodies are JSON. Create and replace requests require valid fields;
patch requests validate any supplied fields. Responses use DTOs and do not expose
JPA entity graphs. Creates return 201, reads and updates return 200, invalid input
returns 400, missing records or owners return 404, and conflicting emails return
409. Empty searches and lists return an empty array.

| Method | Path | Description |
| --- | --- | --- |
| POST | `/api/profiles` | Create an organizer profile (`create`, `OrganizerProfileCreateRequest`) |
| GET | `/api/profiles` | List profiles (`findAll`) |
| GET | `/api/profiles/{id}` | Get one profile (`findById`) |
| PUT | `/api/profiles/{id}` | Replace profile fields (`replace`, `OrganizerProfileReplaceRequest`) |
| PATCH | `/api/profiles/{id}` | Partially update profile fields (`patch`, `OrganizerProfilePatchRequest`) |
| GET | `/api/profiles/search?tag=environment` | Find profiles by cause (`searchByTag`) |
| POST | `/api/listings` | Create a shift (`create`, `VolunteerShiftCreateRequest`) |
| GET | `/api/listings` | List shifts (`findAll`) |
| GET | `/api/listings/{id}` | Get one shift (`findById`) |
| PUT | `/api/listings/{id}` | Replace shift fields and owner (`replace`, `VolunteerShiftReplaceRequest`) |
| PATCH | `/api/listings/{id}` | Partially update shift fields (`patch`, `VolunteerShiftPatchRequest`) |
| GET | `/api/listings/search?tag=cleanup` | Find shifts by tag (`searchByTag`) |
| GET | `/api/listings/by-owner/{ownerId}` | List an owner's shifts (`findByOwnerId`) |

## Sample flow

Create the organizer:

```sh
curl -X POST http://localhost:8080/api/profiles \
  -H 'Content-Type: application/json' \
  -d '{"organizationName":"River Cleanup Collective","contactEmail":"river-team@example.test","mission":"Organizes riverside cleanups","causes":["environment"]}'
```

Use the returned organizer `id` to create a listing:

```sh
curl -X POST http://localhost:8080/api/listings \
  -H 'Content-Type: application/json' \
  -d '{"title":"Riverside sorting shift","description":"Saturday 09:00 at the east entrance","causeTags":["cleanup"],"organizerId":1}'
```

Search by tag and retrieve the shift under its organizer:

```sh
curl 'http://localhost:8080/api/profiles/search?tag=environment'
curl 'http://localhost:8080/api/listings/search?tag=cleanup'
curl 'http://localhost:8080/api/listings/by-owner/1'
```

Authentication, pagination, event publishing, capacity, sign-ups, and
cancellations are outside this lab's scope.
