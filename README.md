# Angaar Labs Studio

A responsive studio portfolio and inquiry website built with Spring Boot, Thymeleaf, Spring Security, Spring Data JPA, Bean Validation, and PostgreSQL in the deployed environment. The project includes public pages, filterable case studies, a validated inquiry form, and an admin CMS.

## Live demo

[Open Angaar Labs Studio](https://angaar-studio.onrender.com)

The live website is deployed from the `main` branch on Render.

## Run locally

Requirements: Java 21+ and Maven 3.9+.

```sh
mvn spring-boot:run
```

Visit [http://localhost:8080](http://localhost:8080). Sample case studies seed themselves on first start. Local development uses an H2 file database under `./data/angaar-studio`; the Render deployment uses PostgreSQL.

### Admin

Open [http://localhost:8080/admin/login](http://localhost:8080/admin/login). Local development defaults are username `admin` and password `change-me-now`. Change these before sharing a local instance. The admin can create, edit, and delete case studies, review inquiries, and update inquiry statuses.

### Routes

- `GET /` home
- `GET /services`, `/about`, `/contact`
- `GET /work` with optional `?category=...` and `?q=...` filters
- `GET /work/{slug}` case study
- `POST /api/inquiries` validated inquiry submission
- `POST /admin/inquiries/{id}/status` authenticated inquiry status update
- `POST /api/admin/case-studies` authenticated case study create/update
- `/admin/**` authenticated studio administration

## Deployment

The repository includes a Java 21 `Dockerfile`, `render.yaml` Blueprint, and deployment instructions in [docs/DEPLOYMENT.md](docs/DEPLOYMENT.md). The Render deployment uses a secret `ADMIN_PASSWORD` configured in Render, and PostgreSQL for app data.

Render's free web service may spin down when idle. Its free Postgres database is deleted 30 days after creation, so this setup is intended for a short evaluation/demo.
