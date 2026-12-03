# Angaar Labs Studio

A responsive portfolio and inquiry website built with Spring Boot, Thymeleaf, Spring Security, Spring Data JPA, Bean Validation, and H2. The `CaseStudy`, `Service`, `Inquiry`, and `Admin` records are persisted in the local database.

## Run locally

Requirements: Java 21+ and Maven 3.9+.

```sh
mvn spring-boot:run
```

Visit `http://localhost:8080`. The sample case studies seed themselves on first start. Data persists in `./data/angaar-studio`.

### Admin

Open `http://localhost:8080/admin/login`. For local development, the defaults are username `admin` and password `change-me-now`. The first run stores the account with a BCrypt password hash in the database. Set `ADMIN_USERNAME` and `ADMIN_PASSWORD` before first deployment to create the intended account. Change the default credentials before sharing a live site. Admin can create, edit, and delete case studies, review inquiries, and move them through New, In progress, and Replied statuses.

### Routes

- `GET /` home
- `GET /services`, `/about`, `/contact`
- `GET /work` with optional `?category=...` and `?q=...` search
- `GET /work/{slug}` case study
- `POST /api/inquiries` validated inquiry submission
- `POST /admin/inquiries/{id}/status` authenticated inquiry status update
- `POST /api/admin/case-studies` authenticated case study create/update
- `/admin/**` authenticated studio administration

## Team branch plan

This project is divided by folders so each teammate can work in a cleanly bounded area. Start everyone from the same `main` commit. Have each teammate create their branch and copy only their assigned files from the matching handoff folder (see `docs/TEAM-HANDOFF.md`). Avoid having multiple teammates edit shared files such as `pom.xml`, `SiteController.java`, `header.html`, or `site.css` at the same time. Merge in the order listed in the handoff guide.

## Configuration

`application.properties` uses an H2 file database for an easy demo. For production, switch to PostgreSQL, set a strong admin password through environment variables, and configure HTTPS and database backups.

## Container deployment

The repository includes a `Dockerfile` for Java 21 hosts. Configure the service to use the repository's Dockerfile and expose the port provided by the host. Set `ADMIN_USERNAME` and a strong `ADMIN_PASSWORD` before the first start. The app writes H2 data under `APP_DATA_DIR`; mount persistent storage at that path if the host uses an ephemeral filesystem. See `docs/DEPLOYMENT.md` for the Render setup notes.
