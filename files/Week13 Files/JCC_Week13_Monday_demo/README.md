# JCC Week 13 Monday starter: Fleet API

Spring Boot 3.5.7, Java 21, Maven. The Week 12 Fleet Manager Part C classes are already in
`src/main/java/net/skillspire/fleet/`, one class per file. Follow the LMS lesson
"Week 13 Mon: Spring Boot and Constructor Injection". The steps below are the same, file by file.

## 0. Open and run (before any TODO)

1. Unzip. In IntelliJ: File > Open, choose the `JCC_Week13_Monday_demo` folder (the one with
   `pom.xml`). Wait for Maven to finish loading. In File > Project Structure, set the Project SDK to JDK 21.
   In Settings > Build, Execution, Deployment > Build Tools > Maven > Runner, set JRE to
   Project JDK (21).
2. Open `FleetApiApplication.java` and click the green arrow next to `main`.
3. Check the Run window. Before `Tomcat started on port 8080` you should see:

   ```
   FleetConfig: created the FleetManager with 4 vehicles
   ```

4. Send `GET http://localhost:8080/vehicles/T-301` with Apidog Fast Request, or open that
   address in the browser. Expected: 404. The browser shows a "Whitelabel Error Page". Tomcat
   is running, but no controller answers that address yet.

Stop the app (red square) before each new run. If the log says
`Port 8080 was already in use`, another process is using that port. Stop any earlier run of
this app and try again.

## 1. VehicleService.java (TODO 1a to 1e)

Add the `@Service` import and annotation, the `private final FleetManager fleet;` field, the
constructor that stores it and prints a line, and `findById(String id)`. The comments in the
file give each line.

**Run checkpoint.** Run `FleetApiApplication` again. Before `Tomcat started on port 8080`:

```
FleetConfig: created the FleetManager with 4 vehicles
VehicleService created; Spring passed in the FleetManager
```

In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expected status is
404 because there is still no controller.

## 2. VehicleController.java (TODO 2a to 2e)

Add the four imports, `@RestController` and `@RequestMapping("/vehicles")`, the
`private final VehicleService service;` field, the constructor, and the
`@GetMapping("/{id}")` method `getVehicle`.

**Run checkpoint.** Run again. Before `Tomcat started on port 8080`:

```
FleetConfig: created the FleetManager with 4 vehicles
VehicleService created; Spring passed in the FleetManager
VehicleController created; Spring passed in the VehicleService
```

In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301`. Expect status 200
and the following JSON body.

```
{"id":"T-301","brand":"Volvo","year":2020,"dailyRate":200}
```

The Run window adds (after Spring's own `Initializing Spring DispatcherServlet` lines on the first request):

```
GET /vehicles/T-301 -> VehicleController.getVehicle
VehicleService.findById(T-301) asks the FleetManager
```

## 3. Try these (no new code)

1. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/T-301` a second time. The two trace lines print again; the three
   "created" lines do not.
2. In Apidog Fast Request, send `GET http://localhost:8080/vehicles/X-999`. Expected today: status 200 with an empty body. Friday changes
   this to 404.
3. Spot the bug: remove `@Service` from `VehicleService` and run. The app stops with
   `APPLICATION FAILED TO START` (details in the lesson). Put `@Service` back.

Optional: `FleetApiApplicationTests` (in `src/test/java`) passes when the app can start.
Right-click it and choose Run.
