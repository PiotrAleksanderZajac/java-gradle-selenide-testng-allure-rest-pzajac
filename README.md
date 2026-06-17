# Java Gradle Selenide + TestNG + RestAssured + Allure
A minimal, clean and production‑ready test automation project using:

- **Java 25**
- **Gradle 9**
- **TestNG**
- **Selenide** (UI tests) (TODO)
- **RestAssured** (API tests) (TODO)
- **Allure TestNG** (reporting)
- **Allure CLI** (local report server)

This project is designed as a clean template for SDET / QA Automation work, with clear structure, reproducible builds and Allure reporting.

---

## 📁 Project structure

```
src
 ├── test
 │    ├── java
 │    │     ├── api        # API tests (RestAssured + Allure)
 │    │     ├── ui         # UI tests (Selenide + Allure)
 │    │     └── base       # Base classes, config, setup
 │    └── resources        # Test resources (optional)
build
 ├── allure-results        # Allure raw results (JSON)
 └── allure-report         # Generated HTML report
```

---

## 🚀 Running tests

### Run all tests
```
./gradlew test
```

### Force re-run (ignores Gradle cache)
```
./gradlew test --rerun-tasks
```

### Clean project + run tests
```
./gradlew clean test
```

---

## 📊 Allure report

### Generate static report
```
./gradlew allureReport
```

### Start local Allure server (recommended)
```
./gradlew allureServe
```

The report will open automatically in your browser.

---

## 🧹 Cleaning results

### Remove all build artifacts (including Allure)
```
./gradlew clean
```

### Manual cleanup (Windows PowerShell)
```
rm -Recurse -Force build/allure-results
rm -Recurse -Force build/allure-report
```

---

## 🧪 Example Test (API)

```java
@Listeners({AllureTestNg.class})
public class CreateUserApiTest {

    @Test
    @Description("Sample API test to verify Allure integration")
    public void shouldCreateUser() {
        step("Executing test");
        Assert.assertTrue(true);
    }

    @Step("Step: {0}")
    private void step(String message) {}
}
```

---

## 🛠 Tech stack

- Java 25
- Gradle 9
- TestNG
- Selenide
- RestAssured
- Allure TestNG
- Allure CLI

---

## 🔧 Useful commands

```
./gradlew test
./gradlew test --rerun-tasks
./gradlew clean
./gradlew allureReport
./gradlew allureServe
```

---

## 📌 Notes

- Allure results are stored in: `build/allure-results`
- Allure report is generated to: `build/allure-report`
- The project uses Java Toolchain → no need to install Java manually
