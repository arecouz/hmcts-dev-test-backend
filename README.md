# HMCTS Dev Test – Backend

Spring Boot backend for creating and viewing tasks.

- Uses **JPA/Hibernate** with **H2** database
- Data stored on disk at `./data/testdb` for persistence across restarts

## Build and run:
```bash
./gradlew build
./gradlew bootRun
```
---
- Backend available at http://localhost:4000 (default port)
- Documentation via SpringDoc OpenAPI at http://localhost:4000/swagger-ui.html (default port)
---
### Tests
The project includes the following tests:
- TaskServiceTest - testing createTask and getAllTasks at service layer
- TaskControllerTest - testing endpoints for getting and creating tasks
Run all tests:
```bash
./gradlew test
```
Test reports are generated at:
```commandline
build/reports/tests/test/index.html
```
