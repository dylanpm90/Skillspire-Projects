# JCC Week 14 Wednesday: keep the Fleet API running and store a report in S3 (student project)

This is Monday's Fleet API (Spring Boot 3.5.7, Java 21, Maven, H2) with today's TODOs. The
comments that say `TODO ... done` are from Week 13. Today's are marked `Wed TODO 1` to `Wed TODO 4b`.
The project builds and runs as given; the new route appears once you finish the TODOs.

The lesson **Week 14 Wed: Keep the Fleet API Running and Store a Report in S3** has the
explanations and the full code. This file is the checklist in the order you use it. Replace
`<public-ip>` with your instance's current Public IPv4 address and `<bucket-name>` with your bucket
name, angle brackets included.

## 1. Start the instance and connect (AWS console, your account's region, for example United States (Ohio) `us-east-2`)

EC2 > select the stopped `fleet-api` > Instance state > Start instance. Wait for **Running** and all status checks to pass, then copy the **new** Public IPv4 address. Check that both inbound rules (22 and 8080) allow your current public IP. If your network changed, update both rules to My IP or use Monday's Custom `/32` fallback. If the instance is missing or your account blocks a step, follow the instructor's demo.

**Windows laptop (PowerShell)**

```powershell
ssh -i "$HOME\.ssh\fleet-key.pem" ec2-user@<public-ip>
```

## 2. Create a private bucket (lesson Exercise 1)

S3 > Create bucket. Choose **General purpose** and the **shared global namespace** if prompted. In your account's region, name it `fleet-reports-<initials>-<4 digits>`. Keep every other default (ACLs disabled, Block all public access on). Write down the full name.

## 3. Create the role and attach it (lesson Exercises 2 and 3)

1. IAM > Roles > Create role. AWS service, use case EC2, no permissions, name `fleet-api-role`.
2. In the role: Add permissions > Create inline policy > JSON. Paste the policy from the lesson,
   with your bucket name in `arn:aws:s3:::<bucket-name>/reports/*`. Name it `fleet-reports-write`.
3. EC2 > select `fleet-api` > Actions > Security > Modify IAM role > `fleet-api-role` > Update IAM role.
   If the role is not listed, wait briefly, refresh the list or page, and retry.

## 4. Write the code (lesson Part 4), in this order

| Step | File | TODO |
|---|---|---|
| 1 | `pom.xml` | `Wed TODO 1`: the `software.amazon.awssdk` `s3` dependency, version 2.30.0. Reload Maven. |
| 2 | `src/main/resources/application.properties` | `Wed TODO 2`: `fleet.report.bucket=` (empty) and `fleet.report.region=us-east-2` (or your account's region code) |
| 3 | `src/main/java/net/skillspire/fleet/FleetReportService.java` | Replace the entire file with the lesson code: `Wed TODO 3a` imports, `3b` fields, `3c` constructor, `3d` `isConfigured()`, `3e` `export()` |
| 4 | `src/main/java/net/skillspire/fleet/FleetController.java` | `Wed TODO 4a`: replace the existing field and constructor; `4b`: add missing imports and the `POST /fleet/export` method below the existing GET summary method. Keep the GET method. |

## 5. Check locally, then build (Windows laptop)

Keep the SSH tab open and open a second IntelliJ Terminal tab on your Windows laptop. Run `java -version` there and confirm it reports Java 21. Run `FleetApiApplication` in IntelliJ, wait for `FleetSeeder: saved 4 vehicles to H2` (after `Started FleetApiApplication`), then use the local PowerShell tab for the command below.

**Windows laptop (PowerShell)**

```powershell
curl.exe -i -X POST http://localhost:8080/fleet/export
```

Expect `HTTP/1.1 503` and `No report bucket set. On EC2 the service sets FLEET_REPORT_BUCKET.`
Stop the app. Then Maven tool window: `clean`, Ctrl+click `verify`, Run. Expect
`Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.

## 6. Copy the JAR and create the service

In the local PowerShell tab, go to the project folder (`Test-Path .\target\fleet-api-0.0.1-SNAPSHOT.jar` gives `True`). Retry only: if `fleet-api.service` already exists from an earlier attempt, first run `sudo systemctl stop fleet-api` in the SSH tab. Then copy:

**Windows laptop (PowerShell)**

```powershell
scp -i "$HOME\.ssh\fleet-key.pem" .\target\fleet-api-0.0.1-SNAPSHOT.jar ec2-user@<public-ip>:/home/ec2-user/
```

Replace `your-bucket-name` in the unit-file block from Part 5, step 2 with your full bucket name. Keep the single quotes and paste the whole block into the SSH tab. Then run the commands below.

**EC2 instance (Linux Bash)**

```bash
sudo systemctl daemon-reload
sudo systemctl enable --now fleet-api
sudo systemctl status fleet-api --no-pager
```

Expect `Active: active (running)`. Before exporting, confirm that the startup log contains `FleetSeeder: saved 4 vehicles to H2`. If the seeder line is missing, wait a few seconds and check again with `sudo journalctl -u fleet-api -b -n 30 --no-pager`.

## 7. Export and check

**Windows laptop (PowerShell)**

```powershell
curl.exe -i -X POST http://<public-ip>:8080/fleet/export
```

Expect `HTTP/1.1 200` and `Saved s3://<bucket-name>/reports/fleet-summary.json`. In the S3 console,
open `reports/fleet-summary.json`: `{"vehicleCount":4,"totalDailyRate":360}`. Its Object URL in a
plain browser tab gives `AccessDenied`, because the bucket is private.
The console's **Open** creates a temporary presigned URL.

Type `exit` in the SSH window, then open `http://<public-ip>:8080/vehicles/T-301` in the browser.
It still answers.

## 8. Stop the instance

EC2 > `fleet-api` > Instance state > Stop instance. Keep the bucket and the role for Friday.
The service starts by itself when the instance starts.

## If something fails

- `HTTP/1.1 503` from EC2: the service has no bucket name. Check the `Environment=` line with
  `cat /etc/systemd/system/fleet-api.service`.
- `HTTP/1.1 500`: read the error with `sudo journalctl -u fleet-api -n 50 --no-pager` and compare it
  with the lesson's Common mistakes. For missing credentials, confirm the attached role, wait briefly and retry; if it still fails, restart the service and retry. For `AccessDenied` or `NoSuchBucket`, compare the actual S3 bucket name, `FLEET_REPORT_BUCKET` and the policy's `Resource` ending in `/reports/*`.
- SSH or the browser times out: new public IP, or your home IP changed (Monday's Common mistakes).
- Never make the bucket public or put access keys in the project to "make it work".
