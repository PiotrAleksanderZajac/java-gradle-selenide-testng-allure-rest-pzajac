# 📘 Java Gradle Selenide + TestNG + RestAssured + Allure

A clean, production‑ready **test automation framework** combining:

- **Java 25**
- **Gradle 9**
- **TestNG**
- **Selenide 7** (UI tests)
- **RestAssured 5** (API tests)
- **Allure TestNG** (reporting)
- **Allure CLI** (local report server)

This repository is designed as a **professional SDET/QA Automation template**, showcasing modern practices for API and UI test automation, clean structure, reproducible builds, and rich reporting.

---

## 🧰 Tech stack

- **Java 25** — modern language features
- **Gradle 9** — fast, reproducible builds
- **TestNG** — flexible test runner
- **Selenide 7** — concise UI automation with automatic waits
- **RestAssured 5** — fluent API testing
- **Allure 2** — reporting with steps, attachments, screenshots
- **Allure‑Selenide** — automatic screenshots + page source on failure

---

## 🚀 Running tests

### Run all tests
./gradlew test

### Force re-run (ignores Gradle cache)
./gradlew test --rerun-tasks

### Clean project + run tests
./gradlew clean test

---

## 📊 Allure report

### Generate static report

./gradlew allureReport

### Start local Allure server (recommended)
./gradlew allureServe

#### or directly via Allure CLI:

allure serve build/allure-results

---

## 🧹 Cleaning results

### Remove all build artifacts (including Allure)

./gradlew clean

### Manual cleanup (Windows PowerShell)

rm -Recurse -Force build/allure-results
rm -Recurse -Force build/allure-report

