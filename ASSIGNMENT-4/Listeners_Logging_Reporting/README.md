# Question 8: Failure Handling, Screenshots, Logging and TestNG Listeners

## 36. Capturing Screenshots Automatically on Test Failure
Implement `ITestListener.onTestFailure(ITestResult result)`, cast `WebDriver` to `TakesScreenshot`, call `getScreenshotAs(OutputType.FILE)`, and save it using `FileUtils.copyFile()`.

## 37. Role of ITestListener and ISuiteListener
- `ITestListener`: Hooks into individual test lifecycle events (`onTestStart`, `onTestSuccess`, `onTestFailure`, `onTestSkipped`).
- `ISuiteListener`: Hooks into suite-level start/finish events (`onStart`, `onFinish`) for setup/teardown and summary reporting.

## 38. Integrating Log4j
Add `log4j-core` to `pom.xml`, configure `src/test/resources/log4j2.xml` with Console and File appenders, and use `LogManager.getLogger(...)` in tests and listeners.

## 39. How Exception Handling Improves Reliability
Using `try-catch` for recoverable exceptions (`NoSuchElementException`, `TimeoutException`) prevents abrupt suite crashes, logs diagnostic details, and allows graceful cleanup.

## 40. Centralized Reporting Mechanism
`CustomTestListener` + `log4j2.xml` captures test name, failure reason, screenshot path, and execution timestamp in `target/logs/automation.log` and `target/screenshots/`.

## How to Run
```bash
mvn test
```
