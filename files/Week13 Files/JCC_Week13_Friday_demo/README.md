# JCC Week 13 Friday starter: verify and package the Fleet API

Spring Boot 3.5.7, Java 21, Maven. This is Wednesday's finished Fleet API (controller, service,
H2 repository, seeder, and the optional POST) plus two given pieces: the `FleetSummary` class and
a `toSummaries` helper at the bottom of `VehicleService`. Follow the LMS lesson
"Week 13 Fri: Verify and Package the Fleet API". The steps below are the same, file by file.

By the end, `target/fleet-api-0.0.1-SNAPSHOT.jar` runs with `java -jar` and answers:

| Request | Status |
|---|---|
| `GET /vehicles/T-301` | 200, the Volvo |
| `GET /vehicles/X-999` | 404 |
| `GET /vehicles` | 200, the four vehicles |
| `GET /fleet/summary` | 200, `vehicleCount` 4 |

## 0. Open and run (before any TODO)

1. Unzip. In IntelliJ: File > Open, choose the `JCC_Week13_Friday_demo` folder (the one with
   `pom.xml`). Wait for Maven to finish loading. In File > Project Structure, set the Project SDK
   to JDK 21. In Settings > Build, Execution, Deployment > Build Tools > Maven > Runner, set JRE to
   Project JDK (21).
2. Open `FleetApiApplication.java` and click the green arrow next to `main`. After
   `Started FleetApiApplication in ... seconds` you should see `FleetSeeder: saved 4 vehicles to H2`.
3. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expected: status 200
   and `{"id":"T-301","brand":"Volvo","year":2020,"dailyRate":200}`.
4. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/X-999`. Expect status 200 with
   an empty body. That is the bug you fix first.

Stop the app (red square) before each new run. If the log says
`Port 8080 was already in use`, another process is using that port. Stop any earlier run of
this app and try again.

## 1. VehicleController.java (TODO 1)

Change `getVehicle` to return `ResponseEntity<VehicleSummary>`: `ResponseEntity.notFound().build()`
when the service returns `null`, otherwise `ResponseEntity.ok(found)`. The comment gives each line.
The two imports are already there from Wednesday's POST.

**Run checkpoint.** Run again. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/X-999`
and expect 404. Send `GET http://localhost:8080/vehicles/T-301` and expect 200 with the same Volvo
JSON.

## 2. VehicleService.java (TODO 2a), then VehicleController.java (TODO 2b)

Add `findAll()` to the service, then the `List` import and the `@GetMapping` method
`getVehicles()` to the controller.

**Run checkpoint.** Run again. In Apidog Fast Request, send `GET http://localhost:8080/vehicles`.
Expect status 200 and a JSON list containing `C-201` (60), `T-301` (200), `E-401` (75) and
`S-501` (25), in any order.

## 3. VehicleService.java (TODO 3a), then FleetController.java (TODO 3b)

Add `summary()` to the service. `FleetController.java` holds only comments: write the whole class
from them.

**Run checkpoint.** Run again. In Apidog Fast Request, send `GET http://localhost:8080/fleet/summary`.
Expect status 200 with this body.

```
{"vehicleCount":4,"totalDailyRate":360}
```

## 4. VehicleControllerTest.java in src/test/java (TODO 4a and 4b)

The imports, annotations and fields are given. Add the two test methods from the comments.

**Test checkpoint.** Right-click `VehicleControllerTest` and choose Run. Two tests pass:
`knownIdReturns200AndJson` and `unknownIdReturns404`. No server starts, so the app does not need
to be stopped first.

Optional: in `VehicleController`, comment out the three `if (found == null)` lines and run the
test again. `unknownIdReturns404` fails with `Status expected:<404> but was:<200>`. Put the
lines back.

## 5. Package and run the JAR

1. Stop the app in IntelliJ (red square). The JAR uses the same port 8080.
2. Open the Maven tool window (the `m` icon on the right). Under Lifecycle, click `clean`, then
   Ctrl+click (Cmd+click on a Mac) `verify`, and click the Run button. Expected near the end:
   `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.
3. Open the Terminal (bottom bar) in the project folder. Run `java -version`. It must say 21.
4. Run `java -jar target/fleet-api-0.0.1-SNAPSHOT.jar`. Wait for
   `Started FleetApiApplication in ... seconds` and `FleetSeeder: saved 4 vehicles to H2`.
5. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`,
   `GET http://localhost:8080/vehicles/X-999`, `GET http://localhost:8080/vehicles` and
   `GET http://localhost:8080/fleet/summary`. Check each response against the table at the top.
6. Press Ctrl+C in the Terminal to stop the JAR.

If `java -version` shows a version older than 21, use the course JDK 21 to run the JAR. Copy the JDK
home path from File > Project Structure > SDKs and run that Java instead. Windows PowerShell:
`& "<JDK home>\bin\java.exe" -jar target/fleet-api-0.0.1-SNAPSHOT.jar`. Mac:
`"<JDK home>/bin/java" -jar target/fleet-api-0.0.1-SNAPSHOT.jar`.

## 6. If ahead: GET /vehicles?brand=Volvo (TODO 5a to 5c)

1. `VehicleRepository.java`, TODO 5a: the `List` import and `findByBrand`.
2. `VehicleService.java`, TODO 5b: `findByBrand(String brand)`.
3. `VehicleController.java`, TODO 5c: the `RequestParam` import, the optional `brand` parameter
   and the `if`.

**Run checkpoint.** Run from IntelliJ. In Apidog Fast Request, send
`GET http://localhost:8080/vehicles?brand=Volvo` and expect 200 with only `T-301`. Send
`GET http://localhost:8080/vehicles` and expect 200 with all four. Send
`GET http://localhost:8080/vehicles?brand=Ford` and expect 200 with `[]`.
