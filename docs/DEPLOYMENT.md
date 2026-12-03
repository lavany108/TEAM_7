# Deployment notes

The project includes a Java 21 Docker build and a Render Blueprint (`render.yaml`) for a free web service backed by free Postgres.

## Deploy on Render

1. Create a Blueprint from `lavany108/TEAM_7` on the `main` branch.
2. Render builds the Docker image and creates the web service and Postgres database from `render.yaml`.
3. Provide a strong `ADMIN_PASSWORD` when Render prompts for the secret.
4. The service uses Render's `PORT` and connects to Postgres using the database properties supplied by the Blueprint.

The free Render web service may spin down when idle. The free Postgres database persists app records, but Render deletes free Postgres databases 30 days after creation. This setup is suitable for a short evaluation/demo, not long-term production storage. Review paid plans and backups before upgrading.

The local default admin credentials are for development only. Set a strong deployment password; changing it after an admin account has already been created does not reset that account's password.
