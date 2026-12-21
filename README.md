# Volunteer Shift Hub

Spring Boot REST API for organizer profiles and their volunteer shift listings.
Each shift has a required JPA relationship to an existing organizer. Causes and
shift tags are stored as relational element collections, and organizer contact
emails are unique.

## Run locally

The default connection expects PostgreSQL at `localhost:5432` and a database
named `volunteer_shift_hub`. It uses the current operating-system username and
an empty password by default, which works with passwordless local PostgreSQL
authentication. Override these settings with `DATABASE_URL`,
`DATABASE_USERNAME`, and `DATABASE_PASSWORD`. Hibernate updates the schema on
startup (`spring.jpa.hibernate.ddl-auto=update`).

With Postgres.app running, create the database from a terminal with:

```sh
psql -d postgres
```

Then enter `CREATE DATABASE volunteer_shift_hub;` and quit with `\q`.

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

## DTO update behavior

Each resource has separate create, replace, patch, and response DTOs. `PUT`
requires the complete editable representation and replaces all editable fields.
`PATCH` changes only non-null fields that are present in the JSON object. In the
current DTO mapping, an omitted field and an explicit JSON `null` both deserialize
to Java `null`, so both mean “leave this field unchanged.” To clear a nullable
field, a dedicated clear operation or a presence-aware patch DTO would be needed;
this API does not treat `null` as a clear instruction. For example, patching only
`{"mission":"Organizes riverside cleanups"}` preserves organization name,
contact email, and causes. The listing equivalent preserves title, tags, and owner.

## Verification checklist

Import `postman/Volunteer-Shift-Hub.postman_collection.json` into Postman, start
the application with PostgreSQL available, and run the collection in order. It
checks profile and listing create, list, retrieve, replace, patch, mixed-case
tag search, empty search results, existing and unknown owners, invalid input,
missing records, duplicate email, and DTO response fields. Its PATCH assertions
check that fields omitted from the request remain unchanged.

For persistence across restart, run the collection through the create requests,
record the returned IDs, stop the application, start it again against the same
PostgreSQL database, then rerun the retrieve requests with those IDs. The expected
result is the same profile and listing data after restart. This requires the same
database and schema; `ddl-auto=update` retains the tables and rows.

### Verification results

- `./mvnw clean -DskipTests compile` completed successfully.
- `./mvnw test` completed successfully (1 test, 0 failures).
- The application started and connected to PostgreSQL at
  `jdbc:postgresql://localhost:5432/volunteer_shift_hub` using the local
  passwordless role.
- The API checklist passed for both resources: create, list, retrieve, replace,
  patch, mixed-case tag search, no matches, invalid input, missing records,
  duplicate email, and existing/unknown owner lookups. The PATCH checks confirmed
  omitted fields were preserved.
- After stopping and restarting the application, GET `/api/profiles/1` and
  `/api/listings/1` returned the records created during verification.
