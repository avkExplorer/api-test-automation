# API Automation — Requirements Document

> **Legend**
> - **Epic ID** format: `CD-XXXX` (4-character alphanumeric)
> - **Story ID** format: `CD-XXXXX` (5-character alphanumeric)
> - **Test Coverage** and **Notes** columns are reserved for future population.

---

## Epic 1 — Weather API Implementation `[CD-8472]`

Spring Boot application (port 8081) that integrates with the **OpenWeatherMap API** to fetch live weather data and exposes full CRUD REST endpoints backed by an in-memory store.

| Epic | Requirement (Stories) | Test Coverage | Notes |
|------|----------------------|---------------|-------|
| CD-8472 | **[CD-84721]** As a user, I want to fetch live weather data for a given city from the OpenWeatherMap external API, so that current temperature, humidity, wind speed, and description are retrieved and saved to the local store (`GET /api/weather/city/{city}`). | | |
| CD-8472 | **[CD-84722]** As a user, I want to retrieve a list of all weather records stored in the in-memory store, so that I can view all previously fetched or manually created entries (`GET /api/weather`). | | |
| CD-8472 | **[CD-84723]** As a user, I want to retrieve a single weather record by its local ID, so that I can inspect a specific entry with full detail (`GET /api/weather/{id}`). | | |
| CD-8472 | **[CD-84724]** As a user, I want to manually create a weather record by providing city, country, temperature, humidity, wind speed, and description, so that I can add data without calling the external API (`POST /api/weather`). | | |
| CD-8472 | **[CD-84725]** As a user, I want to update an existing weather record by ID with new field values, so that I can correct or refresh stored data (`PUT /api/weather/{id}`). | | |
| CD-8472 | **[CD-84726]** As a user, I want to delete a weather record by its local ID, so that stale or unwanted entries can be removed from the store (`DELETE /api/weather/{id}`). | | |
| CD-8472 | **[CD-84727]** As a developer, I want an interactive Swagger UI (powered by springdoc-openapi) available at `/swagger-ui/index.html`, so that all six endpoints are documented with try-it-out capability, parameter descriptions, and example request/response bodies. | | |
| CD-8472 | **[CD-84728]** As a consumer, I want every API response wrapped in a standard envelope `{ success, message, data }` with appropriate HTTP status codes (200, 201, 404, 500), so that error handling and response parsing are consistent across all endpoints. | | |

---

## Epic 2 — JSONPlaceholder API Implementation `[CD-5619]`

Spring Boot application (port 8082) that proxies and mirrors **JSONPlaceholder** endpoints locally while adding full in-memory CRUD support for Posts, Comments, and Users across three independent controllers.

### Posts Resource (`/api/posts`)

| Epic | Requirement (Stories) | Test Coverage | Notes |
|------|----------------------|---------------|-------|
| CD-5619 | **[CD-56191]** As a user, I want to fetch all posts from the JSONPlaceholder external API, so that the full list of 100 posts is returned and available for viewing (`GET /api/posts`). | | |
| CD-5619 | **[CD-56192]** As a user, I want to retrieve a single post by its ID from JSONPlaceholder, so that I can view the title, body, and author of a specific post (`GET /api/posts/{id}`). | | |
| CD-5619 | **[CD-56193]** As a user, I want to retrieve all posts authored by a specific user ID, so that I can filter posts by author (`GET /api/posts/user/{userId}`). | | |
| CD-5619 | **[CD-56194]** As a user, I want to create a new post by providing userId, title, and body, so that the post is mirrored to JSONPlaceholder and stored locally (`POST /api/posts`). | | |
| CD-5619 | **[CD-56195]** As a user, I want to update an existing post by ID with new title and body values, so that the stored post reflects the latest changes (`PUT /api/posts/{id}`). | | |
| CD-5619 | **[CD-56196]** As a user, I want to delete a post by its ID, so that the entry is removed from the local store (`DELETE /api/posts/{id}`). | | |

### Comments Resource (`/api/comments`)

| Epic | Requirement (Stories) | Test Coverage | Notes |
|------|----------------------|---------------|-------|
| CD-5619 | **[CD-56197]** As a user, I want to fetch all comments from the JSONPlaceholder external API, so that the complete list of comments is returned (`GET /api/comments`). | | |
| CD-5619 | **[CD-56198]** As a user, I want to retrieve a single comment by its ID, so that I can view the comment's name, email, and body (`GET /api/comments/{id}`). | | |
| CD-5619 | **[CD-56199]** As a user, I want to fetch all comments associated with a specific post ID, so that I can see all discussion on a given post (`GET /api/comments/post/{postId}`). | | |
| CD-5619 | **[CD-56200]** As a user, I want to create a new comment by providing postId, name, email, and body, so that the comment is added to the local store (`POST /api/comments`). | | |
| CD-5619 | **[CD-56201]** As a user, I want to update an existing comment by ID with revised fields, so that comment content can be corrected (`PUT /api/comments/{id}`). | | |
| CD-5619 | **[CD-56202]** As a user, I want to delete a comment by its ID, so that it is removed from the local store (`DELETE /api/comments/{id}`). | | |

### Users Resource (`/api/users`)

| Epic | Requirement (Stories) | Test Coverage | Notes |
|------|----------------------|---------------|-------|
| CD-5619 | **[CD-56203]** As a user, I want to fetch all users from the JSONPlaceholder external API, so that the full list of user profiles (name, username, email, phone, website) is returned (`GET /api/users`). | | |
| CD-5619 | **[CD-56204]** As a user, I want to retrieve a single user by their ID, so that I can view a specific user's profile details (`GET /api/users/{id}`). | | |
| CD-5619 | **[CD-56205]** As a user, I want to create a new user by providing name, username, email, phone, and website, so that the user is added to the local store (`POST /api/users`). | | |
| CD-5619 | **[CD-56206]** As a user, I want to update an existing user by ID with new profile field values, so that user information remains current (`PUT /api/users/{id}`). | | |
| CD-5619 | **[CD-56207]** As a user, I want to delete a user by their ID, so that the user record is removed from the local store (`DELETE /api/users/{id}`). | | |
| CD-5619 | **[CD-56208]** As a developer, I want an interactive Swagger UI available at `/swagger-ui/index.html` with three tagged sections (Posts, Comments, Users), so that all 17 endpoints are documented with try-it-out capability and example payloads. | | |
| CD-5619 | **[CD-56209]** As a consumer, I want every API response wrapped in a standard envelope `{ success, message, data }` with appropriate HTTP status codes (200, 201, 404, 500), so that error handling is uniform across all three resource controllers. | | |

---

## Epic 3 — RandomUser API Implementation `[CD-3847]`

Spring Boot application (port 8083) that integrates with the **RandomUser.me API** to generate and manage random user profiles. Fetched users are stored in-memory and fully manageable via eight REST endpoints with extended response metadata (`totalRecords`).

| Epic | Requirement (Stories) | Test Coverage | Notes |
|------|----------------------|---------------|-------|
| CD-3847 | **[CD-38471]** As a user, I want to fetch a configurable number of random users from the RandomUser.me external API using a `count` query parameter, so that the profiles are parsed, stored locally, and returned in a single response (`GET /api/users/random?count={n}`). | | |
| CD-3847 | **[CD-38472]** As a user, I want to fetch a random user profile filtered by a specific nationality code (e.g. IN, US, FR), so that I can seed the store with users from a particular country (`GET /api/users/random/nationality/{nat}`). | | |
| CD-3847 | **[CD-38473]** As a user, I want to retrieve the full list of all user profiles currently in the in-memory store, so that I can browse all accumulated fetched and manually created users (`GET /api/users`). | | |
| CD-3847 | **[CD-38474]** As a user, I want to retrieve a single stored user profile by their local auto-assigned ID, so that I can inspect all fields including gender, name, email, phone, city, country, picture, and nationality (`GET /api/users/{id}`). | | |
| CD-3847 | **[CD-38475]** As a user, I want to search stored users by full country name (case-insensitive), so that I can filter the in-memory store to see only users from a given country (`GET /api/users/search?country={country}`). | | |
| CD-3847 | **[CD-38476]** As a user, I want to manually create and add a user profile by providing all required fields (gender, firstName, lastName, email, phone, city, country, picture, nationality), so that I can insert test data without calling the external API (`POST /api/users`). | | |
| CD-3847 | **[CD-38477]** As a user, I want to update an existing stored user profile by ID with new field values, so that profile information can be corrected or refreshed (`PUT /api/users/{id}`). | | |
| CD-3847 | **[CD-38478]** As a user, I want to delete a stored user profile by ID, so that the record is permanently removed from the in-memory store (`DELETE /api/users/{id}`). | | |
| CD-3847 | **[CD-38479]** As a developer, I want an interactive Swagger UI available at `/swagger-ui/index.html` grouping all 8 endpoints under a "Random Users" tag, so that each endpoint is documented with parameter descriptions, nationality code examples, and try-it-out capability. | | |
| CD-3847 | **[CD-38480]** As a consumer, I want every API response wrapped in an extended envelope `{ success, message, data, totalRecords }` with appropriate HTTP status codes (200, 201, 404, 500), so that consumers can track result counts alongside the standard success/error metadata. | | |

---

*Document generated: 2026-03-26 | Project: API_Automation*
