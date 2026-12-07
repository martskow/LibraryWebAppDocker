# Library Management System

A web-based library management application built with **Spring Boot**, **React**, **MySQL** and **Docker Compose**.

The application allows a librarian to manage library users and books. The entire system can be started with a single Docker Compose command.

## Technologies

- **Backend:** Java 17, Spring Boot, Spring Data JPA, Spring Security
- **Frontend:** React, TypeScript, Axios
- **Database:** MySQL 8
- **Authentication:** JWT
- **Deployment:** Docker, Docker Compose

## Features

- Librarian authentication using JWT
- User management by the librarian
- Book management
- Book availability tracking
- Database initialization with sample books and an initial librarian account
- Containerized frontend, backend and database

## Project structure

```text
LibraryApp-Docker/
├── LibrarySpringProject/   # Spring Boot backend
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── LibraryReact/           # React frontend
│   ├── src/
│   ├── package.json
│   └── Dockerfile
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

## Requirements

Before running the application, install:

- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- Docker Compose (included with Docker Desktop)

Make sure Docker Desktop is running.

You do **not** need to install Java, Maven, Node.js or MySQL locally. Docker builds and runs all required services.

## Configuration

1. Clone or download this repository.
2. In the project root directory, create a file named `.env`.
3. Copy the contents of `.env.example` into `.env`.
4. Replace the example passwords and JWT secret with your own values.

The `.env` file contains environment variables used by Docker Compose. Do not commit this file to GitHub.

## Running the application

Open a terminal in the project root directory (the directory containing `docker-compose.yml`) and run:

```bash
docker compose up --build
```

Docker Compose will:

1. Build the backend image.
2. Build the frontend image.
3. Start the MySQL database.
4. Wait for the database health check to pass.
5. Start the Spring Boot backend.
6. Start the React frontend served by Nginx.

The first startup may take a few minutes because Docker needs to download dependencies and build the images.

## Accessing the application

Once all containers are running:

| Service | URL |
|---|---|
| Frontend | http://localhost:3000 |
| Backend | http://localhost:8081 |
| MySQL | localhost:3306 |

Open **http://localhost:3000** in your browser to use the application.

## Initial librarian account

On the first database initialization, the backend automatically creates an initial librarian account.

| Field | Value |
|---|---|
| Username | `librarian1` |
| Password | `librarian1` |

**Note:** These are demo credentials. Change them before using the application in a production environment.

The initial librarian is created only if an account with the configured username does not already exist.

## Sample data

The application initializes the database with three sample books:

- Harry Potter i Kamień Filozoficzny — J.K. Rowling
- Podręcznik programowania — Jan Kowalski
- Lalka — Bolesław Prus

Sample books are added only if they do not already exist in the database.

## Stopping the application

To stop the containers, run:

```bash
docker compose down
```

Database data is stored in a Docker volume and is preserved when containers are stopped.

To stop the application and remove the database volume as well, run:

```bash
docker compose down -v
```

**Warning:** The second command permanently removes the database data stored in the Docker volume.

## Notes

- The frontend communicates with the backend at `http://localhost:8081`.
- The backend connects to MySQL using the Docker Compose service name `mysql`.
- The database schema is managed by Hibernate using `spring.jpa.hibernate.ddl-auto=update`.
- Configuration and credentials are supplied through environment variables.
