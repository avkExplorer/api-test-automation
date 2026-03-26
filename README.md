# API Test Automation Framework

A Gradle-based BDD test automation framework using **Cucumber**, **JUnit 4**, and **REST Assured** for acceptance testing three Spring Boot microservice APIs.

---

## Applications Under Test

This repository provides acceptance test coverage for three Spring Boot 2.7.18 microservice APIs that act as proxy/aggregator layers over public third-party APIs. All three use in-memory storage (`ConcurrentHashMap`), Java 11, Spring WebFlux, and expose Swagger UI at `/swagger-ui.html`.

| Application | Port | External API | Description |
|---|---|---|---|
| **weather-api-app** | 8081 | [OpenWeatherMap](https://openweathermap.org/) | Fetches live weather data by city, with full CRUD for manual records |
| **randomuser-api-app** | 8083 | [RandomUser.me](https://randomuser.me/) | Generates random user profiles by count or nationality, with full CRUD |
| **jsonplaceholder-api-app** | 8082 | [JSONPlaceholder](https://jsonplaceholder.typicode.com/) | Proxies Users, Posts, and Comments with full CRUD per resource |

---

## Architecture Overview

```mermaid
graph LR
    subgraph Test Framework
        A[Cucumber Feature Files] --> B[Step Definitions]
        B --> C[REST Assured API Helper]
    end

    subgraph APIs Under Test
        C -->|port 8081| D[Weather API]
        C -->|port 8082| E[JSONPlaceholder API]
        C -->|port 8083| F[Random User API]
    end

    subgraph External Services
        D -->|WebClient| G[OpenWeatherMap]
        E -->|WebClient| H[JSONPlaceholder.typicode.com]
        F -->|WebClient| I[RandomUser.me]
    end
```

---

## Tech Stack

| Layer | Technology | Version |
|---|---|---|
| BDD Framework | Cucumber Java | 7.15.0 |
| Test Runner | JUnit 4 | 4.13.2 |
| HTTP Client | REST Assured | 5.4.0 |
| Assertions | Hamcrest | 2.2 |
| JSON Processing | Jackson Databind | 2.15.3 |
| Schema Validation | REST Assured JSON Schema Validator | 5.4.0 |
| Build Tool | Gradle | 7.6.1 |
| Java | OpenJDK | 11 |

---

## Project Structure

```
api-test-automation/
├── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
└── src/test/
    ├── java/com/qa/automation/
    │   ├── config/
    │   │   └── ConfigReader.java              # Loads base URLs from config.properties
    │   ├── utils/
    │   │   ├── ApiHelper.java                 # REST Assured wrapper (GET, POST, PUT, DELETE)
    │   │   └── TestContext.java               # Shared state across steps within a scenario
    │   ├── hooks/
    │   │   └── Hooks.java                     # @Before/@After hooks (logging, context reset)
    │   ├── runners/
    │   │   ├── WeatherApiTestRunner.java      # Runs @weather tagged tests
    │   │   ├── RandomUserApiTestRunner.java   # Runs @randomuser tagged tests
    │   │   ├── JsonPlaceholderApiTestRunner.java  # Runs @jsonplaceholder tagged tests
    │   │   └── AllTestsRunner.java            # Runs all feature files
    │   └── stepdefinitions/
    │       ├── common/
    │       │   └── CommonSteps.java           # Shared steps (status code, success field, list checks)
    │       ├── weather/
    │       │   └── WeatherApiSteps.java       # Weather-specific Given/When/Then implementations
    │       ├── randomuser/
    │       │   └── RandomUserApiSteps.java    # Random User-specific step implementations
    │       └── jsonplaceholder/
    │           └── JsonPlaceholderApiSteps.java # JSONPlaceholder steps (Users, Posts, Comments)
    └── resources/
        ├── config.properties                  # API base URLs and timeout settings
        └── features/
            ├── weather/
            │   ├── weather_fetch.feature      # External API fetch scenarios
            │   └── weather_crud.feature       # Manual CRUD scenarios
            ├── randomuser/
            │   ├── randomuser_fetch.feature   # Random user generation scenarios
            │   └── randomuser_crud.feature    # User record CRUD scenarios
            └── jsonplaceholder/
                ├── users.feature              # User resource CRUD scenarios
                ├── posts.feature              # Post resource CRUD + filtering
                └── comments.feature           # Comment resource CRUD + filtering
```

---

## Feature Files and Coverage

### Weather API (`weather-api-app` — Port 8081)

**Endpoints:**

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/weather/city/{city}` | Fetch live weather from OpenWeatherMap |
| GET | `/api/weather` | Retrieve all stored weather records |
| GET | `/api/weather/{id}` | Retrieve a weather record by ID |
| POST | `/api/weather` | Create a weather record manually |
| PUT | `/api/weather/{id}` | Update an existing weather record |
| DELETE | `/api/weather/{id}` | Delete a weather record |

#### `weather_fetch.feature` — 4 Scenarios

| # | Scenario | Type | Tags |
|---|---|---|---|
| 1 | Fetch weather data for a valid city | Positive | @smoke |
| 2 | Fetch weather data for multiple valid cities (4 cities) | Positive | — |
| 3 | Fetch weather data for an invalid city | Negative | — |
| 4 | Fetched weather data is persisted in storage | Positive | — |

#### `weather_crud.feature` — 9 Scenarios

| # | Scenario | Operation | Type | Tags |
|---|---|---|---|---|
| 1 | Create a new weather record | CREATE | Positive | @smoke |
| 2 | Create weather record and verify persistence | CREATE + READ | Positive | — |
| 3 | Retrieve all weather records | READ | Positive | @smoke |
| 4 | Retrieve weather record by valid ID | READ | Positive | — |
| 5 | Retrieve weather record by non-existent ID | READ | Negative | — |
| 6 | Update an existing weather record | UPDATE | Positive | @smoke |
| 7 | Update a non-existent weather record | UPDATE | Negative | — |
| 8 | Delete an existing weather record | DELETE | Positive | @smoke |
| 9 | Verify deleted weather record no longer exists | DELETE + READ | Positive | — |
| 10 | Delete a non-existent weather record | DELETE | Negative | — |

---

### Random User API (`randomuser-api-app` — Port 8083)

**Endpoints:**

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/users/random?count={n}` | Fetch N random users from RandomUser.me |
| GET | `/api/users/random/nationality/{nat}` | Fetch random users by nationality code |
| GET | `/api/users` | Retrieve all stored users |
| GET | `/api/users/{id}` | Retrieve a stored user by ID |
| GET | `/api/users/search?country={country}` | Search stored users by country |
| POST | `/api/users` | Create a user manually |
| PUT | `/api/users/{id}` | Update an existing user |
| DELETE | `/api/users/{id}` | Delete a stored user |

#### `randomuser_fetch.feature` — 6 Scenarios

| # | Scenario | Type | Tags |
|---|---|---|---|
| 1 | Fetch a single random user | Positive | @smoke |
| 2 | Fetch multiple random users | Positive | — |
| 3 | Fetch random users with default count | Positive | — |
| 4 | Fetch random users by nationality (5 nationalities) | Positive | — |
| 5 | Fetched random users are persisted in storage | Positive | — |
| 6 | Search stored users by country | Positive | — |

#### `randomuser_crud.feature` — 9 Scenarios

| # | Scenario | Operation | Type | Tags |
|---|---|---|---|---|
| 1 | Create a new user manually | CREATE | Positive | @smoke |
| 2 | Create user and verify persistence | CREATE + READ | Positive | — |
| 3 | Retrieve all stored users | READ | Positive | @smoke |
| 4 | Retrieve user by valid ID | READ | Positive | — |
| 5 | Retrieve user by non-existent ID | READ | Negative | — |
| 6 | Search users by country name | READ | Positive | — |
| 7 | Update an existing user | UPDATE | Positive | @smoke |
| 8 | Update a non-existent user | UPDATE | Negative | — |
| 9 | Delete an existing user | DELETE | Positive | @smoke |
| 10 | Verify deleted user no longer exists | DELETE + READ | Positive | — |
| 11 | Delete a non-existent user | DELETE | Negative | — |

---

### JSONPlaceholder API (`jsonplaceholder-api-app` — Port 8082)

**Endpoints:**

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/users` | Retrieve all users |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Create a new user |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |
| GET | `/api/posts` | Retrieve all posts |
| GET | `/api/posts/{id}` | Get post by ID |
| GET | `/api/posts/user/{userId}` | Get posts by user ID |
| POST | `/api/posts` | Create a new post |
| PUT | `/api/posts/{id}` | Update a post |
| DELETE | `/api/posts/{id}` | Delete a post |
| GET | `/api/comments` | Retrieve all comments |
| GET | `/api/comments/{id}` | Get comment by ID |
| GET | `/api/comments/post/{postId}` | Get comments by post ID |
| POST | `/api/comments` | Create a new comment |
| PUT | `/api/comments/{id}` | Update a comment |
| DELETE | `/api/comments/{id}` | Delete a comment |

#### `users.feature` — 8 Scenarios

| # | Scenario | Operation | Type | Tags |
|---|---|---|---|---|
| 1 | Retrieve all users | READ | Positive | @smoke |
| 2 | Retrieve user by valid ID | READ | Positive | — |
| 3 | Retrieve user by non-existent ID | READ | Negative | — |
| 4 | Create a new user | CREATE | Positive | @smoke |
| 5 | Create user with all fields populated | CREATE | Positive | — |
| 6 | Update an existing user | UPDATE | Positive | @smoke |
| 7 | Update a non-existent user | UPDATE | Negative | — |
| 8 | Delete an existing user | DELETE | Positive | @smoke |
| 9 | Delete a non-existent user | DELETE | Negative | — |

#### `posts.feature` — 9 Scenarios

| # | Scenario | Operation | Type | Tags |
|---|---|---|---|---|
| 1 | Retrieve all posts | READ | Positive | @smoke |
| 2 | Retrieve post by valid ID | READ | Positive | — |
| 3 | Retrieve post by non-existent ID | READ | Negative | — |
| 4 | Retrieve posts by user ID | READ | Positive | — |
| 5 | Retrieve posts for multiple users (3 users) | READ | Positive | — |
| 6 | Create a new post | CREATE | Positive | @smoke |
| 7 | Create post with specific user ID | CREATE | Positive | — |
| 8 | Update an existing post | UPDATE | Positive | @smoke |
| 9 | Update a non-existent post | UPDATE | Negative | — |
| 10 | Delete an existing post | DELETE | Positive | @smoke |
| 11 | Delete a non-existent post | DELETE | Negative | — |

#### `comments.feature` — 9 Scenarios

| # | Scenario | Operation | Type | Tags |
|---|---|---|---|---|
| 1 | Retrieve all comments | READ | Positive | @smoke |
| 2 | Retrieve comment by valid ID | READ | Positive | — |
| 3 | Retrieve comment by non-existent ID | READ | Negative | — |
| 4 | Retrieve comments by post ID | READ | Positive | — |
| 5 | Retrieve comments for multiple posts (3 posts) | READ | Positive | — |
| 6 | Create a new comment | CREATE | Positive | @smoke |
| 7 | Create comment on specific post | CREATE | Positive | — |
| 8 | Update an existing comment | UPDATE | Positive | @smoke |
| 9 | Update a non-existent comment | UPDATE | Negative | — |
| 10 | Delete an existing comment | DELETE | Positive | @smoke |
| 11 | Delete a non-existent comment | DELETE | Negative | — |

---

## Test Coverage Summary

```mermaid
pie title Test Scenarios by API
    "Weather API" : 14
    "Random User API" : 17
    "JSONPlaceholder API" : 28
```

### Overall Numbers

| Metric | Count |
|---|---|
| Feature files | 7 |
| Total scenarios | 59 |
| Smoke test scenarios | 16 |
| Positive scenarios | 42 |
| Negative scenarios | 17 |
| APIs covered | 3 |
| Endpoints covered | 31 |

### Coverage by CRUD Operation

```mermaid
pie title Scenario Distribution by Operation
    "CREATE" : 12
    "READ" : 26
    "UPDATE" : 8
    "DELETE" : 13
```

### Coverage Matrix

| API | CREATE | READ | UPDATE | DELETE | Negative | Total |
|---|---|---|---|---|---|---|
| Weather — Fetch | — | 3 | — | — | 1 | 4 |
| Weather — CRUD | 2 | 3 | 2 | 3 | 3 | 10 |
| Random User — Fetch | — | 6 | — | — | 0 | 6 |
| Random User — CRUD | 2 | 4 | 2 | 3 | 3 | 11 |
| JSONPlaceholder — Users | 2 | 3 | 2 | 2 | 3 | 9 |
| JSONPlaceholder — Posts | 2 | 5 | 2 | 2 | 3 | 11 |
| JSONPlaceholder — Comments | 2 | 5 | 2 | 2 | 3 | 11 |

---

## Test Execution Flow

```mermaid
flowchart TD
    A[Start Test Suite] --> B{Select Runner}
    B -->|@weather| C[WeatherApiTestRunner]
    B -->|@randomuser| D[RandomUserApiTestRunner]
    B -->|@jsonplaceholder| E[JsonPlaceholderApiTestRunner]
    B -->|All| F[AllTestsRunner]

    C --> G[weather_fetch.feature]
    C --> H[weather_crud.feature]
    D --> I[randomuser_fetch.feature]
    D --> J[randomuser_crud.feature]
    E --> K[users.feature]
    E --> L[posts.feature]
    E --> M[comments.feature]

    G --> N[Step Definitions]
    H --> N
    I --> N
    J --> N
    K --> N
    L --> N
    M --> N

    N --> O[ApiHelper - REST Assured]
    O --> P[API Under Test]
    P --> Q[Assertions & Validation]
    Q --> R[Cucumber HTML + JSON Reports]
```

---

## How to Run

### Prerequisites

- Java 11+
- All three API apps running on their respective ports (8081, 8082, 8083)

### Run All Tests

```bash
./gradlew cucumberTest
```

### Run by API

```bash
# Weather API tests only
./gradlew test --tests "*WeatherApiTestRunner"

# Random User API tests only
./gradlew test --tests "*RandomUserApiTestRunner"

# JSONPlaceholder API tests only
./gradlew test --tests "*JsonPlaceholderApiTestRunner"
```

### Run by Tag

```bash
# Smoke tests only
./gradlew cucumberTest -Dcucumber.filter.tags="@smoke"

# Weather CRUD only
./gradlew cucumberTest -Dcucumber.filter.tags="@weather-crud"

# JSONPlaceholder posts only
./gradlew cucumberTest -Dcucumber.filter.tags="@jsonplaceholder-posts"

# All negative tests
./gradlew cucumberTest -Dcucumber.filter.tags="@negative"
```

### Available Tags

| Tag | Scope |
|---|---|
| `@weather` | All Weather API tests |
| `@weather-fetch` | Weather external fetch tests |
| `@weather-crud` | Weather CRUD operation tests |
| `@randomuser` | All Random User API tests |
| `@randomuser-fetch` | Random user generation tests |
| `@randomuser-crud` | Random User CRUD tests |
| `@jsonplaceholder` | All JSONPlaceholder API tests |
| `@jsonplaceholder-users` | User resource tests |
| `@jsonplaceholder-posts` | Post resource tests |
| `@jsonplaceholder-comments` | Comment resource tests |
| `@smoke` | Smoke tests across all APIs |
| `@positive` | Happy-path scenarios |
| `@negative` | Error/edge-case scenarios |

---

## Test Reports

After execution, reports are generated at:

| Report | Path |
|---|---|
| Weather HTML | `build/reports/cucumber/weather-report.html` |
| Weather JSON | `build/reports/cucumber/weather-report.json` |
| Random User HTML | `build/reports/cucumber/randomuser-report.html` |
| Random User JSON | `build/reports/cucumber/randomuser-report.json` |
| JSONPlaceholder HTML | `build/reports/cucumber/jsonplaceholder-report.html` |
| JSONPlaceholder JSON | `build/reports/cucumber/jsonplaceholder-report.json` |
| All Tests HTML | `build/reports/cucumber/all-tests-report.html` |

---

## Configuration

API base URLs and timeouts are defined in `src/test/resources/config.properties`:

```properties
weather.api.base.url=http://localhost:8081
jsonplaceholder.api.base.url=http://localhost:8082
randomuser.api.base.url=http://localhost:8083
connection.timeout=10000
socket.timeout=10000
```

To run against a different environment, update these URLs before execution or pass them as system properties.
