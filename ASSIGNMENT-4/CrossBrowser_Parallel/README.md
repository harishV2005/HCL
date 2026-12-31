# Question 9: Cross-Browser Testing and Parallel Execution

## 41. Configuring ChromeDriver, FirefoxDriver, and EdgeDriver
Selenium 4's built-in **Selenium Manager** automatically downloads and configures `ChromeDriver`, `FirefoxDriver`, and `EdgeDriver`. Use `ChromeOptions`, `FirefoxOptions`, and `EdgeOptions` inside a switch/factory method.

## 42. Browser Parameterization Using TestNG XML
Define `<parameter name="browser" value="chrome"/>` inside each `<test>` block in `testng.xml` and read it with `@Parameters("browser")` in `@BeforeMethod`.

## 43. Configuring Parallel Execution in TestNG
Set `parallel="tests" thread-count="2"` (or `3`) in `<suite>` in `testng.xml`, and use `ThreadLocal<WebDriver>` so parallel threads do not overwrite each other's driver instance.

## 44. Possible Reasons for Browser-Specific Failures
- CSS/JS rendering differences across Blink (Chrome/Edge) and Gecko (Firefox)
- Timing/synchronization differences in JavaScript execution
- Different handling of file uploads, alerts, or native date pickers

## 45. Cross-Browser Execution Strategy with Separate Reports
Use separate `<test name="ChromeTest">` and `<test name="EdgeTest">` blocks in `testng.xml` (or ExtentReports/Allure tagged by browser parameter) so TestNG generates per-browser results in `target/surefire-reports/`.

## How to Run
```bash
mvn test
```
