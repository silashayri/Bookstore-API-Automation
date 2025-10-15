## Bookstore API Automation

High-quality API test automation suite for the FakeRestAPI Bookstore services using Java 17, Maven, JUnit 5, and RestAssured. The framework emphasizes clarity, reuse, scalability, and CI/CD readiness with rich HTML reporting (Extent Reports).

### Contents
- Overview
- Tech Stack
- Architecture & Project Structure
- Setup & Configuration
- How to Run (Local, Docker, Jenkins)
- Test Strategy & Conventions
- Reporting
- Troubleshooting
- Maintenance & Contribution

### Overview
Targets FakeRestAPI endpoints:
- Books: `/api/v1/Books`, `/api/v1/Books/{id}` (GET, POST, PUT, DELETE)
- Authors: `/api/v1/Authors`, `/api/v1/Authors/{id}` (GET, POST, PUT)

### Tech Stack
- Language: Java 17
- Build: Maven 3.9+
- Test Framework: JUnit 5
- HTTP/BDD: RestAssured 5
- Assertions: Hamcrest/AssertJ
- Data: JavaFaker
- Reporting: ExtentReports (Spark HTML) + Surefire JUnit XML
- CI/CD: Jenkins (pipeline), Docker

### Architecture & Project Structure
Layered design for maintainability and reuse.

```
src/test/java/com/example/bookstore/
  config/
    Config.java                 # Env/System property configuration
  core/
    BaseTest.java               # Common test bootstrap
    RestClient.java             # Shared RequestSpecification
    ExtentReportExtension.java  # JUnit 5 extension for Extent
  clients/
    BooksClient.java            # Books API wrapper
    AuthorsClient.java          # Authors API wrapper
  models/
    Book.java
    Author.java
  utils/
    DataFactory.java            # Valid/invalid test data builders
  tests/
    books/
      BooksHappyPathTest.java
      BooksEdgeCasesTest.java
    authors/
      AuthorsHappyPathTest.java
      AuthorsEdgeCasesTest.java

src/test/resources/
  extent-config.xml             # Extent theme/config

Dockerfile
Jenkinsfile
pom.xml
```

Key design points:
- Single source of truth for base URI and timeouts: `Config.getBaseUrl()`, `Config.getTimeoutMs()`
- Shared `RequestSpecification` with JSON defaults and logging in `RestClient`
- Thin API clients isolate HTTP details from tests
- Tests focus on behavior (status codes, bodies, persistence)

### Setup & Configuration
Prerequisites:
- JDK 17+
- Maven 3.9+
- Docker (optional for containerized runs)

Configuration options:
- Base URL (required):
  - System prop: `-DbaseUrl=https://fakerestapi.azurewebsites.net`
  - or Environment: `export BASE_URL=https://fakerestapi.azurewebsites.net`
- Request timeout (ms):
  - Environment: `export REQ_TIMEOUT_MS=10000`

`Config.java` resolves precedence: System property `baseUrl` > Env `BASE_URL` > default `https://fakerestapi.azurewebsites.net`.

### How to Run
Local:
```bash
  mvn clean test -DbaseUrl=https://fakerestapi.azurewebsites.net
```

Run subsets by JUnit 5 tags:
```bash
  #Smoke (happy paths)
 mvn -DincludeTags=smoke test

  #Edge cases
 mvn -DincludeTags=edge test
```

Docker:
```bash
  docker build -t bookstore-tests:latest .
docker run --rm \
  -e BASE_URL=https://fakerestapi.azurewebsites.net \
  -v "$PWD/target:/app/target" \
  bookstore-tests:latest
```

Jenkins (Pipeline):
- `Jenkinsfile` builds the Docker image, runs tests in a container, publishes JUnit XML, and archives Extent HTML.
- Configure a Jenkins string credential or env named `FAKE_REST_API_BASE_URL` to inject the target base URL, or edit the pipeline to use a literal.

### Test Strategy & Conventions
- Coverage
  - Books: GET all, GET by id, POST, PUT, DELETE (happy + edge)
  - Authors: GET all, GET by id, POST, PUT (happy + edge)
- Data
  - `DataFactory` creates valid payloads and invalid variants for negative tests
- Resilience
  - Where the demo API returns variable codes (e.g., 200 vs 201 on create), match using flexible assertions
  - GET by ID tests use existing IDs from list endpoints to avoid persistence instability
- Tagging
  - `@Tag("smoke")` for happy paths
  - `@Tag("edge")` for negative/edge cases

### Reporting
- Extent HTML report:
  - Output: `target/reports/extent/index.html`
  - Configurable via `src/test/resources/extent-config.xml`
- JUnit XML:
  - Output: `target/surefire-reports/*.xml`
- Jenkins post actions:
  - `junit` to publish test results
  - `archiveArtifacts` to keep HTML reports

### Troubleshooting
- NullPointerException in `ExtentReportExtension`
  - Fixed with null-safety guards; ensure tests are annotated with `@ExtendWith(ExtentReportExtension.class)` (already in base tests)
- 404 on GET by ID after POST
  - Demo API may not persist reliably; tests now fetch an existing ID from GET all first
- Timeouts/Intermittent network
  - Increase `REQ_TIMEOUT_MS` env; verify network/proxy
- Jenkins cannot archive reports
  - Ensure `target` is mounted from the container and post actions are enabled

### Maintenance & Contribution
- Code style
  - Prefer descriptive names, small focused methods, minimal test logic in assertions
- Adding new endpoints
  - Create a client in `clients/`, model in `models/` if needed, data builders in `utils/`, and corresponding tests under `tests/<resource>/`
- CI updates
  - Extend `Jenkinsfile` stages; keep reports under `target/` for artifact archiving

### License
This project is licensed under the MIT License. You are free to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, subject to the conditions in the license.

<p align="center">Made with love ❤️ | Silas h</p>



