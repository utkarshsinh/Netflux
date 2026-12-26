# Netflux

Netflux is a Spring Boot learning project based on the `com.vinsguru` movie
recommendation example. Pick a favorite genre to see matching films, or switch
to **All Movies** to browse the full catalog without changing your preference.

The [customer service](customer-service) serves the page and calls the
[movie service](movie-service) for both views. The browser uses a single origin.

| Recommended Movies | All Movies |
| --- | --- |
| [![Two action recommendations](docs/recommended-movies.png)](docs/recommended-movies.png) | [![Six titles across four genres](docs/all-movies.png)](docs/all-movies.png) |

These screenshots show a local run with a synthetic viewer and a mock movie
service. The [original project screenshot](https://github.com/user-attachments/assets/17c8ae3c-0a24-4106-bafa-20e40c926cf3) is also available.

## Run with sample data

Use JDK 21, Maven 3.9 and Docker. The test launchers start separate, temporary
PostgreSQL databases with the bundled [customer](customer-service/src/test/resources/init-db.sql)
and [movie](movie-service/src/test/resources/init-db.sql) fixtures. No AWS
credentials or existing database are needed.

From the repository root, start the movie service in one terminal.

```sh
mvn -f movie-service/pom.xml spring-boot:test-run \
  -Dspring-boot.run.jvmArguments=-Dapi.version=1.44 \
  "-Dspring-boot.run.arguments=--server.address=127.0.0.1 --server.port=7070 --spring.cloud.aws.secretsmanager.enabled=false"
```

Once it starts, run the customer service from the repository root in a second terminal.

```sh
mvn -f customer-service/pom.xml spring-boot:test-run \
  -Dspring-boot.run.jvmArguments=-Dapi.version=1.44 \
  "-Dspring-boot.run.arguments=--server.address=127.0.0.1 --server.port=8090 --spring.cloud.aws.secretsmanager.enabled=false"
```

Open [Netflux](http://127.0.0.1:8090/) to see three action recommendations
for the first sample customer. Select **All Movies** to see all six titles.
The same catalog is available from the customer service.

```sh
curl -fsS http://127.0.0.1:8090/api/movies
```

Press Ctrl+C in each terminal to stop the services. The commands use Docker
API 1.44 for compatibility with the bundled Testcontainers version on Docker 29.

## Test the catalog route

Run the two focused tests with Java and Maven alone. They use a mock movie
service to check a mixed-genre list and an empty catalog.

```sh
mvn -f customer-service/pom.xml -Dtest=MovieCatalogControllerTests test
```
