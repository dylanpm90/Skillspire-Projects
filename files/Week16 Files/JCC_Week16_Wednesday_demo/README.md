# JCC Week 16 Wednesday starter: a GitHub Actions pipeline for the Fleet API

The Fleet API after Week 16 Monday (Java 21, Spring Boot 3.5.7, H2, 11 tests), plus a `.gitignore`
and a pipeline file with `Wed TODO` comments. Lesson: **Week 16 Wed: Automate Tests and Deployment
with GitHub Actions**.

## Open and run (Windows laptop, IntelliJ)

1. Unzip into a folder that is not inside another Git repository, open the folder that has `pom.xml`,
   and set the Project SDK and Maven Runner JRE to JDK 21.
2. Maven tool window > **Lifecycle** > **test**. As given:
   `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.

## New for today

| File | What it is |
|---|---|
| `.gitignore` | Given. `target/`, `logs/`, `.idea/`, `*.iml` and `*.pem` stay out of the repository |
| `.github/workflows/ci.yml` | The pipeline. Given: its name, `on: push` to `main`, and a `test` job that only checks out the code. Wed TODO 1 to 4c complete it |
| `README.md` | This file. GitHub shows it on the repository page |

The folder names start with a dot. If you do not see them in IntelliJ's Project view, they are still
there: `git status` lists them.

## Steps, in the order of the lesson

Each push starts a run in the repository's **Actions** tab. Plan on five pushes; split TODO 3 and 4 only if ahead. Check staged files with `git status` before the first commit; never commit keys or secrets.

| Step | Where | Lesson part | The run after the push |
|---|---|---|---|
| First push (`git init` to `git push -u origin main`) | IntelliJ Terminal (PowerShell) | Part 2 | `test` green, checkout only |
| Wed TODO 1, 2 | `ci.yml` | Part 4 | `test` green, `Tests run: 11` in the log |
| Wed TODO 3a to 3c, 4a, 4b (4c if ahead) | `ci.yml` | Parts 5, 6 | Both green, artifact `fleet-api-jar`, `Smoke test passed` |
| Break: comment out the `id` check in `VehicleController.addVehicle` | `VehicleController.java` | Part 7 | `test` red, `deploy` skipped |
| Fix: restore the check | `VehicleController.java` | Part 7 | Both green |

After each change (PowerShell, in the project folder):

```powershell
git add .
git commit -m "Describe the change"
git push
```

Keep the links to the red run and the green run (or screenshots): they are the evidence for
Assignment Part 2.

Push the break and fix separately; capture pending results in lab. If the full green pipeline has not passed, finish it before breaking the check.
