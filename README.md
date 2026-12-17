# Selenium Grid with Docker

Cross-browser UI tests built with Java, Selenium WebDriver, TestNG, and Selenium Grid. Docker Compose starts a Grid with Chrome, Firefox, and Edge nodes, plus video-recorder services.

## Requirements

- Java 23
- Maven 3.6 or newer
- Docker Desktop (or Docker Engine) with the Docker Compose plugin

## Project layout

```text
.
├── .github/
│   └── workflows/
├── docker-compose.yml
├── pom.xml
├── testng.xml
└── src/
    ├── main/java/org/example/
    └── test/java/org/example/
        ├── base/       # Test setup and teardown
        ├── driver/     # Remote WebDriver factory
        ├── pages/      # Page Object classes
        └── tests/      # TestNG test classes
```

## Start Selenium Grid

From the project root, start the Grid and browser nodes:

```bash
docker compose up -d
```

Check that the containers are running:

```bash
docker compose ps
```

The Grid UI and status endpoint are available at [http://localhost:4444](http://localhost:4444) and [http://localhost:4444/status](http://localhost:4444/status). The test driver connects to `http://localhost:4444/wd/hub`.

## Run the cross-browser suite

With the Grid running, execute the TestNG suite:

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

`testng.xml` runs `LoginTest` against Chrome, Firefox, and Edge in parallel. Surefire reports are written under `target/surefire-reports`.

Stop and remove the Grid containers when finished:

```bash
docker compose down
```

## Test credentials

The valid-login test currently defines its demo-site credentials in `src/test/java/org/example/tests/LoginTest.java`. Use only a dedicated test account; do not put production credentials or other secrets in source control.
