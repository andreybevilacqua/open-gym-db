FROM postgres:18-alpine

# Optional: run initialization SQL/shell scripts on first startup (only when data dir is empty)
# COPY ./init.sql /docker-entrypoint-initdb.d/

# Optional: custom PostgreSQL configuration
# COPY ./postgresql.conf /usr/local/share/postgresql/postgresql.conf.sample

ENV POSTGRES_DB=appdb \
    POSTGRES_USER=appuser
    POSTGRES_PASSWORD=pass

EXPOSE 5432