# User Mini Project

Micronaut mini project for User CRUD and email notifications.

## Features

- User CRUD: create, list, edit, delete
- Validation:
  - email format
  - unique email
  - name required
- Password is stored as hash (`BCrypt`)
- Send emails via SMTP:
  - welcome email when user is created
  - profile update email when user is updated

## Tech Stack

- Micronaut + Java
- Micronaut Views JTE
- Micronaut Data JDBC
- Flyway
- PostgreSQL
- Micronaut Email (JavaMail)
- Docker Compose (PostgreSQL + Mailpit)

## Run Locally

### 1) Start infrastructure

```bash
docker compose up -d
```

This starts:

- PostgreSQL at `localhost:5432`
- Mailpit SMTP at `localhost:1025`
- Mailpit UI at [http://localhost:8025](http://localhost:8025)

### 2) Start the app

```bash
./gradlew run
```

Open app: [http://localhost:8080/users](http://localhost:8080/users)

## Quick Verification

1. Create a new user at `/users/create`.
2. Check Mailpit UI to verify welcome email received.Ï
3. Edit the user at `/users/edit/{id}` and save.
4. Check Mailpit UI to verify update notification email received.
5. Try creating a user with duplicate email to verify unique validation.
