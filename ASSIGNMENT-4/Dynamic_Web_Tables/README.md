# Question 5: Automating Dynamic Web Tables

## 21. Identifying Total Rows and Columns Dynamically
- **Rows:** `driver.findElements(By.xpath("//table[@id='transactionsTable']/tbody/tr")).size()`
- **Columns:** `driver.findElements(By.xpath("//table[@id='transactionsTable']/thead/tr/th")).size()`

## 22. XPath Expression for Customer ID C102
`//table[@id='transactionsTable']/tbody/tr[td[1]='C102']`

## 23. Retrieving Amount and Status for C102
Using relative XPath from the located row:
- Amount: `./td[4]`
- Status: `./td[5]`

## 24. Traversing Rows and Columns Dynamically
Use nested loops over `rows.size()` and `cols.size()` with parameterized XPath `//table/tbody/tr[" + i + "]/td[" + j + "]` to inspect any cell regardless of row count changes.

## 25. Validation Mechanism
Extract the status text for the target customer and assert `Assert.assertEquals(status, "Success")`.

## How to Run
```bash
mvn test
```
