IMAGE_NAME := my-postgres
CONTAINER_NAME := postgres-db
VOLUME_NAME := pgdata
PORT := 5432
DB_NAME := appdb
DB_USER := appuser
DB_PASSWORD := pass

.PHONY: build run stop start restart logs shell clean

build:
	docker build -t $(IMAGE_NAME) .

run: build
	docker run -d \
		--name $(CONTAINER_NAME) \
		-e POSTGRES_DB=$(DB_NAME) \
		-e POSTGRES_USER=$(DB_USER) \
		-e POSTGRES_PASSWORD=$(DB_PASSWORD) \
		-p $(PORT):5432 \
		-v $(VOLUME_NAME):/var/lib/postgresql \
		$(IMAGE_NAME)

stop:
	docker stop $(CONTAINER_NAME)

start:
	docker start $(CONTAINER_NAME)

restart: stop start

logs:
	docker logs -f $(CONTAINER_NAME)

shell:
	docker exec -it $(CONTAINER_NAME) psql -U $(DB_USER) -d $(DB_NAME)

clean:
	docker rm -f $(CONTAINER_NAME) || true
	docker volume rm $(VOLUME_NAME) || true