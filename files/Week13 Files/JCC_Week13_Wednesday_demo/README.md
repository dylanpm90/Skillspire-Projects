# JCC Week 13 Wednesday starter: Fleet API with Spring Data JPA and H2

Spring Boot 3.5.7, Java 21, Maven. This is Monday's finished Fleet API (controller, service,
FleetManager) plus today's new pieces: the JPA and H2 dependencies in `pom.xml`, the database
settings in `application.properties`, and the `VehicleEntity` class. Follow the LMS lesson
"Week 13 Wed: Spring Data JPA and H2". The steps below are the same, file by file.

## 0. Open and run (before any TODO)

1. Unzip. In IntelliJ: File > Open, choose the `JCC_Week13_Wednesday_demo` folder (the one with
   `pom.xml`). Wait for Maven to finish loading (it downloads Spring Data JPA, Hibernate and H2
   the first time). In File > Project Structure, set the Project SDK to JDK 21.
   In Settings > Build, Execution, Deployment > Build Tools > Maven > Runner, set JRE to
   Project JDK (21).
2. Open `FleetApiApplication.java` and click the green arrow next to `main`.
3. Check the Run window. Among the startup lines you should see a
   `Hibernate: create table vehicles (...)` line and Monday's three lines:

   ```
   FleetConfig: created the FleetManager with 4 vehicles
   VehicleService created; Spring passed in the FleetManager
   VehicleController created; Spring passed in the VehicleService
   ```

   A `WARN` line about `spring.jpa.open-in-view` is expected. You can ignore it.
4. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301` (or open it in the
   browser). Expected: status 200 and `{"id":"T-301","brand":"Volvo","year":2020,"dailyRate":200}`.
   The Run window shows `VehicleService.findById(T-301) asks the FleetManager`: the data still
   comes from Monday's list. The H2 table exists but is empty.

Stop the app (red square) before each new run. If the log says
`Port 8080 was already in use`, another process is using that port. Stop any earlier run of
this app and try again.

## 1. VehicleRepository.java (TODO 1a and 1b)

Add the `JpaRepository` import and the interface
`public interface VehicleRepository extends JpaRepository<VehicleEntity, String> { }`.

**Run checkpoint.** Run. Spring Data's startup log now reports one JPA repository interface. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expect status 200 and the same Volvo JSON as before. The Run window still says `asks the FleetManager`.

## 2. FleetSeeder.java (TODO 2)

Select every line from `import java.util.List;` down to the last `}` and press Ctrl+/
(Cmd+/ on a Mac) to remove the `//` markers. Read the class with the lesson (Part 3).

**Run checkpoint.** Run again. After `Started FleetApiApplication in ... seconds`, the Run
window shows eight `Hibernate:` lines (a select and an insert for each vehicle), one
`select count(*)` line, and then:

```
FleetSeeder: saved 4 vehicles to H2
```

In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expect status 200 with the same Volvo JSON as in step 0, and `asks the FleetManager` in the Run window. The rows are in H2 and the service still reads Monday's list.

## 3. VehicleService.java (TODO 3a to 3c)

Change the field and the constructor parameter from `FleetManager` to `VehicleRepository`,
change the two messages, and look the vehicle up with
`repository.findById(id).orElse(null)`. The comments in the file give each line.

**Run checkpoint.** Run again. Among the startup lines:

```
VehicleService created; Spring passed in the VehicleRepository
VehicleController created; Spring passed in the VehicleService
```

In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expected: the same
status 200 and the same JSON as in step 0. The Run window now shows:

```
GET /vehicles/T-301 -> VehicleController.getVehicle
VehicleService.findById(T-301) asks the VehicleRepository
```

followed by a `Hibernate: select ...` line: that is the SQL Spring Data ran for you.

## 4. FleetConfig.java and FleetManager.java (TODO 4)

Delete both files (right-click > Delete). Nothing uses them any more.

**Run checkpoint.** Run again. The `FleetConfig: created the FleetManager with 4 vehicles` line
is gone. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expect status 200 with the same Volvo JSON as in step 0. In that URL, try `C-201`, `E-401` and `S-501` for daily rates of 60, 75 and 25. `X-999` still returns status 200 with an empty body. On Friday it will return 404.

## 5. Optional lab, after class: POST /vehicles (TODO 5a to 5c)

1. `VehicleService.java`, TODO 5a: add `add(VehicleEntity vehicle)`.
2. `VehicleController.java`, TODO 5b: add the four imports.
3. `VehicleController.java`, TODO 5c: add the `@PostMapping` method `addVehicle`.

**Run checkpoint.** Run again. In Apidog Fast Request, send `POST http://localhost:8080/vehicles`
with the header `Content-Type: application/json` and this body:

```
{"id":"V-601","type":"Van","brand":"Ford","year":2021,"dailyRate":90}
```

Expected: status 201 and `{"id":"V-601","brand":"Ford","year":2021,"dailyRate":90}`. Then
`GET http://localhost:8080/vehicles/V-601` returns the same JSON. Stop and restart the app and
send the GET again: the body is empty, because H2 starts empty and the seeder adds only the
four Part C vehicles. Always send an `id`: we choose the IDs, so the database does not make one.

Optional: `FleetApiApplicationTests` (in `src/test/java`) checks that the application context
loads. Right-click it and choose Run.
