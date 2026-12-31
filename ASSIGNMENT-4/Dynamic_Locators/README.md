# Question 1: Dynamic Web Element Identification and Locator Strategy

## 1. Why the Existing Selenium Script Fails
The script uses a fixed `By.id("login_btn_123")` locator. Because the application generates a new random numeric suffix on every page refresh (`login_btn_123`, `login_btn_456`, `login_btn_789`), the exact ID no longer exists in the DOM on subsequent runs, causing `NoSuchElementException`.

## 2. Dynamic XPath and CSS Selector
- **Dynamic XPath:** `//button[starts-with(@id, 'login_btn_')]` (or `//button[contains(@id, 'login_btn_')]`)
- **Dynamic CSS Selector:** `button[id^='login_btn_']`

## 3. Difference Between Absolute XPath and Relative XPath
| Feature | Absolute XPath | Relative XPath |
|---|---|---|
| Starting point | Starts from root node `/html/body/...` | Starts from anywhere in DOM `//tagname` |
| Stability | Fragile; breaks if any parent element changes | Stable; targets specific attributes or text |
| Length | Long and hard to read | Short, clean, and maintainable |

## 4. Recommended Locator Strategy
1. **Prefer stable attributes** (`data-testid`, `name`, `class`, or visible text `//button[text()='Login']`).
2. **Use partial attribute matching** (`starts-with`, `contains`, or CSS `^=`) when a prefix/suffix is constant.
3. **Avoid absolute XPath** and auto-generated dynamic IDs.

## 5. How to Run
```bash
mvn test
```
