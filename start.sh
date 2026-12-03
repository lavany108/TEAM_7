#!/bin/sh
set -eu

if [ -n "${DB_HOST:-}" ]; then
  : "${DB_PORT:?DB_PORT is required when using PostgreSQL}"
  : "${DB_NAME:?DB_NAME is required when using PostgreSQL}"
  : "${DB_USER:?DB_USER is required when using PostgreSQL}"
  : "${DB_PASSWORD:?DB_PASSWORD is required when using PostgreSQL}"
  export SPRING_DATASOURCE_URL="jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}"
  export SPRING_DATASOURCE_DRIVER_CLASS_NAME="org.postgresql.Driver"
  export SPRING_DATASOURCE_USERNAME="$DB_USER"
  export SPRING_DATASOURCE_PASSWORD="$DB_PASSWORD"
fi

exec java -jar /app/app.jar
