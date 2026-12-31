# Question 6: TestNG Configuration and Data-Driven Testing

## 26. Using @DataProvider
`@DataProvider` returns a `Object[][]` (or `Iterator<Object[]>`) containing multiple username/password/expected-result combinations. TestNG automatically invokes the `@Test` method once per row, eliminating duplicate test scripts.

## 27. TestNG Test Method
See `src/test/java/com/hcl/q6/DataDrivenLoginTest.java`.

## 28. @BeforeMethod, @AfterMethod, and @Test
- `@BeforeMethod`: Runs before each test iteration (e.g., launching browser).
- `@Test`: Marks the actual test case.
- `@AfterMethod`: Runs after each test iteration (e.g., closing browser).

## 29. priority, dependsOnMethods, and invocationCount
- `priority`: Controls execution order (`priority = 1` runs before `priority = 2`).
- `dependsOnMethods`: Ensures a test only runs if the specified dependency passes.
- `invocationCount`: Repeats a test method N times.

## 30. Parallel Execution
Configuring `parallel="methods" thread-count="2"` in `testng.xml` (with `ThreadLocal<WebDriver>`) runs multiple datasets simultaneously, reducing total suite execution time.

## How to Run
```bash
mvn test
```
