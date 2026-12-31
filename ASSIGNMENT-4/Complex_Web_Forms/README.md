# Question 4: Automating Complex Web Forms and User Interactions

## 16. Suitable Selenium Methods for Each Form Element
- **Text Box:** `sendKeys("text")`, `clear()`
- **Radio Button:** `click()`, `isSelected()`
- **Dropdown:** `Select` class (`selectByVisibleText()`, `selectByValue()`, `selectByIndex()`)
- **Checkboxes:** `click()`, `isSelected()`, `isEnabled()`
- **File Upload:** `sendKeys("/absolute/path/to/file")` on `<input type="file">`
- **Submit Button:** `click()` or `submit()`

## 17. How Select Class Handles Single-Select and Multi-Select Dropdowns
- **Single-select:** `selectByVisibleText()`, `selectByValue()`, `selectByIndex()`
- **Multi-select:** Same `selectBy*` methods can be called multiple times; `isMultiple()` checks if multi-select is supported, and `deselectAll()`, `deselectByVisibleText()`, etc., remove selections.

## 18. Automating Dynamically Enabled Checkboxes
Select the dependent dropdown option first, then use `WebDriverWait` with `ExpectedConditions.elementToBeClickable(locator)` and verify `checkbox.isEnabled()` before clicking.

## 19. Uploading a Certificate Using Selenium
Locate the `<input type="file">` element and pass the absolute file path using `sendKeys(filePath)`—no OS file dialog interaction is needed.

## 20. How to Run
```bash
mvn test
```
