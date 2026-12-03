# Deployment notes

The app can run as a Java 21 Docker service using the repository `Dockerfile`.

## Render setup

1. Create a Web Service from `lavany108/TEAM_7` and select the `main` branch.
2. Choose Docker as the runtime; Render will build from the root `Dockerfile`.
3. Set `ADMIN_USERNAME` and a strong `ADMIN_PASSWORD` before the first deployment.
4. The service listens on the host-provided `PORT` (default `8080`).
5. The app stores inquiry and case-study records in H2 under `APP_DATA_DIR` (default `/data` in the container). To preserve records across restarts and deploys, attach a persistent disk mounted at `/data`.

Render's free web services do not support persistent disks. Do not use a free service for an evaluation where submitted inquiries must survive restarts. Review the current plan and storage cost in the Render dashboard before creating a paid service.

The default admin credentials are for local development only. Configure the environment variables before the first production start; changing them after an admin account has already been created does not reset that account's password.
