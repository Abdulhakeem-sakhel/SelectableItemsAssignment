# Selectable Items - Selenium Assignment

This is a simple automation code using **Selenium WebDriver** and **TestNG** in Java.

## What it does

It automates tests on the [DemoQA Selectable](https://demoqa.com/selectable) page.

### Test Scenarios

1. **Select from List**
   - Make sure the "List" tab is active (by default it is).
   - Select the item: **"Dapibus ac facilisis in"**
   - Check that the item becomes active by checking its CSS class.

2. **Select from Grid**
   - Click the "Grid" tab.
   - Select the item: **"Three"**
   - Check that the item becomes active by checking its CSS class.


### About the TestBase class

`TestBase` holds the **base URL** (`https://demoqa.com`) and the WebDriver setup/teardown (`@BeforeClass` / `@AfterClass`).
Each test class (like `TestSelectablePage`) extends it and only needs to provide the **path** (e.g., `/selectable`) by overriding `getPath()`.

### Two different ways to select items

I solved selecting items in two different ways just to practice:

- **List:** I used `findElements` to get all `<li>` tags, then looped through them with a `for` loop until I found the one with the matching text.
- **Grid:** I built an XPath directly with the item text (like `//div[@id='gridContainer']//li[text()='Three']`) and found it directly using `findElement`.

### Screenshots
![test-run](images/test-run.png)