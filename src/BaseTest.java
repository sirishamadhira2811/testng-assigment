package com.example.testmuai;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    protected RemoteWebDriver driver;
    protected WebDriverWait wait;
    protected String sessionId;

    @Parameters({"browserName", "browserVersion", "platformName", "baseUrl"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(String browserName, String browserVersion, String platformName, String baseUrl) throws Exception {
        String username = System.getenv("LT_USERNAME");
        String accessKey = System.getenv("LT_ACCESS_KEY");
        if (username == null || accessKey == null) {
            throw new IllegalStateException("Please set LT_USERNAME and LT_ACCESS_KEY environment variables.");
        }
        // Trim any whitespace from credentials
        username = username.trim();
        accessKey = accessKey.trim();

        MutableCapabilities browserOptions = getOptions(browserName);
        browserOptions.setCapability("browserVersion", browserVersion);
        browserOptions.setCapability("platformName", platformName);

        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("project", "TestNG_Assignment");
        ltOptions.put("build", "Assignment-" + System.currentTimeMillis());
        ltOptions.put("name", this.getClass().getSimpleName());
        ltOptions.put("network", true);
        ltOptions.put("video", true);
        ltOptions.put("visual", true);
        ltOptions.put("console", "true");
        ltOptions.put("w3c", true);

        browserOptions.setCapability("LT:Options", ltOptions);

        String gridUrlString = String.format("https://%s:%s@hub.lambdatest.com/wd/hub", username, accessKey);
        URL gridUrl = new URL(gridUrlString);
        driver = new RemoteWebDriver(gridUrl, browserOptions);
        sessionId = driver.getSessionId().toString();
        System.out.println("Started session: " + sessionId);

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(20));

        driver.get(baseUrl);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        waitUntilDomReady();
    }

    protected void waitUntilDomReady() {
        ExpectedCondition<Boolean> domReady = wd ->
                "complete".equals(((JavascriptExecutor) wd).executeScript("return document.readyState"));
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(domReady);
    }

    private MutableCapabilities getOptions(String browserName) {
        switch (browserName.toLowerCase()) {
            case "chrome":
                return new ChromeOptions();
            case "microsoftedge":
            case "edge":
                return new EdgeOptions();
            case "firefox":
                return new FirefoxOptions();
            case "internet explorer":
            case "ie":
                return new InternetExplorerOptions();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            driver = null;
            wait = null;
        }
    }
}
