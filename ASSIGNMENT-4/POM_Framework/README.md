# Question 7: Designing an Automation Framework Using Page Object Model

## 31. Limitations of the Existing Architecture
Putting all scripts in a single Java class mixes locators, test data, and assertions together. Any UI change requires editing multiple places, causing code duplication, poor readability, and high maintenance cost.

## 32. Page Object Model (POM) Framework Design
Each module (Login, Product Search, Add to Cart, Payment, Order Confirmation) is represented as a separate Page Class containing its locators and user actions.

## 33. Separation of Page Classes and Test Classes
- **Page Classes (`src/main/java/.../pages`):** Store `WebElement` locators and reusable page methods. No TestNG assertions.
- **Test Classes (`src/test/java/.../tests`):** Orchestrate page methods and perform TestNG assertions.

## 34. Role of PageFactory and Object Repository
- **PageFactory:** Initializes `@FindBy` annotated `WebElement`s lazily via `PageFactory.initElements(driver, this)`.
- **Object Repository:** Centralizes locators (in Page Classes or `.properties` files) so UI changes are updated in one place.

## 35. Maven Project Structure
- `src/main/java/com/hcl/q7/pages/` (Page Classes)
- `src/main/java/com/hcl/q7/utils/` (Reusable `WaitUtils`)
- `src/test/java/com/hcl/q7/tests/` (TestNG Test Classes)
- `testng.xml` & `pom.xml`

## How to Run
```bash
mvn test
```
