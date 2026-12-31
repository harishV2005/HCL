# Question 2: Handling Synchronization Issues Using Wait Mechanisms

## 6. Root Cause of the Failure
The script executes faster than the application's asynchronous server response (5–10 seconds). Immediately after clicking Login, the `account-balance` element is not yet present in the DOM, so Selenium throws `NoSuchElementException`.

## 7. Implicit Wait vs Explicit Wait vs Fluent Wait
| Feature | Implicit Wait | Explicit Wait | Fluent Wait |
|---|---|---|---|
| Scope | Global for all `findElement` calls | Specific to a single element/condition | Specific to a single element/condition |
| Conditions | Only checks element presence | Supports rich `ExpectedConditions` (visibility, clickable, text, etc.) | Supports custom conditions, polling interval, and ignored exceptions |
| Flexibility | Low | High | Highest |

## 8. Most Appropriate Wait Mechanism
**Explicit Wait (`WebDriverWait`)** is the most appropriate choice here because only the account balance retrieval takes 5–10 seconds. Applying a global Implicit Wait would slow down negative checks elsewhere, whereas Explicit Wait targets the exact condition (`visibilityOfElementLocated`) and proceeds as soon as the element appears.

## 9. Java Code
See `src/test/java/com/hcl/q2/WaitMechanismTest.java`.

## 10. How Intelligent Waits Using AI Improve Test Stability
AI-based intelligent waits monitor network/XHR activity, DOM mutation rates, and historical load times to dynamically adjust wait thresholds instead of relying on static timeouts, reducing both flaky failures and unnecessary waiting.

## How to Run
```bash
mvn test
```
