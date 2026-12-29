# JCC Week 16 Monday starter: integration tests and a mocked recall service

The Fleet API from Week 14 Friday (Java 21, Spring Boot 3.5.7, H2), plus today's given classes and
`Mon TODO` comments. Lesson: **Week 16 Mon: Integration Testing and Mocking Endpoints**.

## Open and run (Windows laptop, IntelliJ)

1. Unzip, open the folder that has `pom.xml`, and set the Project SDK and Maven Runner JRE to JDK 21.
2. Maven tool window > **Lifecycle** > **test**. As given:
   `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.
   `FleetIntegrationTest` and `RecallIntegrationTest` have no tests yet, so they do not run.

## Given for today

| File | What it is |
|---|---|
| `RecallStatus.java` | A record: the JSON the recall service sends, and what `GET /vehicles/{id}/recalls` answers |
| `RecallClient.java` | Calls the external recall service with Spring's `RestClient` (except Mon TODO 6) |
| `RecallController.java` | `GET /vehicles/{id}/recalls` returns 404 for an unknown vehicle and 200 on success. A refused connection gives 500 before Mon TODO 6 and 503 after it. |
| `application.properties` | `recall.base-url=http://localhost:9090` (nothing answers there) and 2-second HTTP client timeouts |
| `src/test/resources/application-test.properties` | The test profile; `recall.base-url=http://recalls.test` is given |
| `RecallIntegrationTest.java` | Imports, annotations, `RECALL_URL` and the two fields |

## TODOs, in the order of the lesson

| Step | File | Lesson part | Tests after it |
|---|---|---|---|
| Mon TODO 1a to 1d | `FleetIntegrationTest.java` | Part 2 | 6 pass |
| Mon TODO 2a | `src/test/resources/application-test.properties` | Part 3 | |
| Mon TODO 2b, 2c | `FleetIntegrationTest.java` | Part 3 | 7 pass |
| Mon TODO 3 | `FleetIntegrationTest.java` | Part 4 | 8 run, `postWithoutIdReturns400` fails (expected) |
| Mon TODO 4 | `VehicleController.java` | Part 4 | 8 pass |
| Mon TODO 5a | `RecallIntegrationTest.java` | Part 5 | 9 pass |
| Mon TODO 5b | `RecallIntegrationTest.java` | Part 5 | 10 run, `recallService500ReturnsFriendly503` fails (expected) |
| Mon TODO 6 | `RecallClient.java` | Part 5 | 10 pass |
| Mon TODO 5c | `RecallIntegrationTest.java` | Part 5 (lab if class runs short of time) | 11 pass |

Finished: `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0`.

## Try the recall check in the running app

Run `FleetApiApplication`, then in the IntelliJ Terminal (PowerShell):

```powershell
curl.exe -i http://localhost:8080/vehicles/T-301/recalls
```

Before Mon TODO 6: `HTTP/1.1 500` (nothing listens on port 9090 and nothing catches the error).
After Mon TODO 6: `HTTP/1.1 503` with `"message":"Recall check unavailable. Try again later."`.
`curl.exe -i http://localhost:8080/vehicles/X-999/recalls` gives `404` either way.
