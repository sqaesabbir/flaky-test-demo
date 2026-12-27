# Flaky Test Demo — Sleep vs Explicit Wait

[![CI](https://github.com/sqaesabbir/flaky-test-demo/actions/workflows/ci.yml/badge.svg)](https://github.com/sqaesabbir/flaky-test-demo/actions/workflows/ci.yml)

A small, focused Selenium + TestNG project that demonstrates **why flaky tests happen** and **how explicit waits fix them**, using a realistic login scenario where a cookie banner appears at a random delay (0-4 seconds) after page load.

## The problem

```java
Thread.sleep(3000);
driver.findElement(By.id("login")).click();
```

If the overlay appears after 3 seconds, the click is intercepted and the test fails intermittently. In 20 runs, **4 failed (20% flake rate)**.

## The fix

Wait for a condition, not a duration:

```java
new WebDriverWait(driver, Duration.ofSeconds(10))
    .until(ExpectedConditions.elementToBeClickable(By.id("login")))
    .click();
```

Explicit-wait version: **20/20 passed (0% flake)**, green in CI on every push.

## Project structure

```
flaky-test-demo/
|-- .github/workflows/ci.yml
|-- config/config.properties
|-- reports/testng-report.html
|-- src/test/java/
|   |-- base/BaseTest.java
|   |-- listeners/TestListener.java
|   |-- pages/LoginPage.java
|   |-- tests/LoginFlakyTest.java
|   `-- utils/ ConfigReader, DataProviders, RetryAnalyzer, WaitUtils
|-- src/test/resources/testng.xml
|-- pom.xml
`-- .gitignore
```

## How to run

```bash
mvn test
mvn test -Dgroups=flaky-demo   # observe the flaky version locally
```

## Key takeaways

- Never sleep, always wait for a condition
- Quarantine flaky tests with an owner and expiry date
- Measure flake rate; protect suite trust
- Keep CI green and meaningful

## Tech stack

Java 17, Selenium WebDriver 4, TestNG 7, Maven, GitHub Actions

## Author

**Md. Sabbir Hossain** — Software Quality Assurance Engineer
[LinkedIn](https://www.linkedin.com/in/sqaesabbir/) | [Blog](https://sabbir-hossain.xyz/blog/flaky-tests-quarantine-fix-or-delete)
