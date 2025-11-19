up:
	docker-compose up -d

down:
	docker-compose down

build:
	mvn clean install

run:
	mvn spring-boot:run

test:
	mvn test

coverage:
	mvn clean verify

clean:
	mvn clean
