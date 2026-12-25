# Application Tracker

A full-stack application for tracking internship and job applications.
I built this project to learn Spring Boot, relational databases, and
frontend–backend communication while creating a tool for my own job search.

## Preview

![Application Tracker interface](docs/ApplicationTrackerScreenShot.png)

## Features

- Create applications with company, position, location, and status.
- View applications stored persistently in PostgreSQL.
- Edit company, position, and location directly on application cards.
- Save inline edits with Enter or by clicking outside; cancel with Escape.
- Update application status using a dropdown.
- Delete applications with confirmation.
- Display feedback for unsuccessful requests.

## Tech Stack

- Java and Spring Boot
- Spring Data JPA and Hibernate
- PostgreSQL and Flyway
- Jakarta Bean Validation
- HTML, CSS, and JavaScript

## What I Learned

- HTTP methods, request bodies, response statuses, and REST endpoints.
- JavaScript events, async/await, Fetch, and DOM manipulation.
- Entity mapping, generated IDs, enums, and repository operations.
- Constructor injection.
- SQL, database permissions, and versioned migrations.
- Backend validation and frontend error handling.
- Reusing editing behavior across multiple fields.
