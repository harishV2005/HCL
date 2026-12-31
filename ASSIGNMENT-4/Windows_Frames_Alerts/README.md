# Question 3: Handling Multiple Windows, Frames and JavaScript Alerts

## 11. Switching from Parent Window to Child Window
Store `driver.getWindowHandle()` as `parentWindow`, click the link/button that opens the new window, iterate over `driver.getWindowHandles()`, and call `driver.switchTo().window(handle)` for the handle that does not match `parentWindow`.

## 12. Identifying and Switching to the Required Iframe
Use `driver.switchTo().frame("customerFrame")` (by ID/name), `frame(index)`, or `frame(webElement)`.

## 13. Retrieving Customer Information from the Frame
Once inside the frame context, locate the element normally using `driver.findElement(By.id("custInfo")).getText()`, then call `driver.switchTo().defaultContent()` to return to the main page.

## 14. Handling the JavaScript Confirmation Alert
Use `Alert alert = driver.switchTo().alert();`, optionally read `alert.getText()`, and call `alert.accept()` to confirm (or `alert.dismiss()` to cancel).

## 15. How to Run
```bash
mvn test
```
