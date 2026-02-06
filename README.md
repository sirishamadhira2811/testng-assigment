# TestNG Assignment – TestMu AI Selenium Grid

A ready-to-run TestNG + Selenium 4 project that implements the three scenarios from the assignment and executes on the TestMu AI (formerly LambdaTest) Selenium Grid with **video, screenshots, console & network logs** enabled via capabilities.

## Scenarios Implemented
1. **Scenario 1 – Explicit Wait + SoftAssert on Title**
   * Waits for DOM readiness and performs a **SoftAssert** against title `"TestMu AI"` (intentionally expected to fail but continue).
2. **Scenario 2 – Checkbox Demo**
   * Opens **Checkbox Demo** → toggles the **Single Checkbox Demo** checkbox: select, verify; unselect, verify.
   * Uses multiple locator strategies: `linkText`, `xpath`, `cssSelector`.
3. **Scenario 3 – JavaScript Alerts**
   * Opens **Javascript Alerts** → clicks **Click Me** → validates alert text `"I am an alert box!"` and accepts it.

## Parallelism & Timeouts
- **Parallel at class level** via `testng.xml` (`parallel="classes"`).
- Each `@Test` has `timeOut = 20000` (20 seconds) as required.
- `@BeforeMethod` launches the browser & navigates to the URL; `@AfterMethod` closes it after each scenario.

## Prerequisites
- **Java 11+** and **Maven** installed.
- A TestMu AI account with **username** and **access key**.

Set your credentials as environment variables (recommended by TestMu AI docs):

```bash
# macOS/Linux
export LT_USERNAME="YOUR_USERNAME"
export LT_ACCESS_KEY="YOUR_ACCESS_KEY"

# Windows PowerShell
$env:LT_USERNAME="YOUR_USERNAME"
$env:LT_ACCESS_KEY="YOUR_ACCESS_KEY"
```

## How to Run
```bash
mvn -q test -D suite=testng.xml
```

### Notes
- The project connects to the grid using the RemoteWebDriver URL pattern from the TestMu AI TestNG docs and passes capabilities via `LT:Options`. See TestMu AI docs and Capabilities Generator for details.
- IE11 is legacy; if it’s not available on your plan, switch that `<test>` block to **Edge** or another supported browser.

## References
- TestNG on TestMu AI (grid URL, TestNG usage): https://www.testmuai.com/support/docs/testng-with-selenium-running-java-automation-scripts-on-testmu-selenium-grid/
- Capabilities Generator (enable video/screenshots/network/console): https://www.testmuai.com/capabilities-generator/
- Explicit waits / WebDriverWait: https://www.testmuai.com/blog/selenium-webdriverwait/
- SoftAssert concept: https://www.testmuai.com/blog/assert-and-verify-in-selenium-webdriver/
- Alerts handling overview: https://www.testmuai.com/learning-hub/alerts-in-selenium/
```
```
