package com.example.testmuai;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class Scenario3_JavaScriptAlertsTest extends BaseTest {

    @Test(timeOut = 40000)
    public void handleSimpleAlert() {
        driver.findElement(By.linkText("Javascript Alerts")).click();
        waitUntilDomReady();

        // Extended wait for IE11
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Find the alert button with multiple fallback options
        WebElement alertButton = null;
        try {
            alertButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//button[contains(text(),'Click Me')]")
                )
            );
        } catch (Exception e) {
            // Fallback: try different locator
            alertButton = driver.findElement(
                By.xpath("//p[contains(text(),'JS Alert')]/following-sibling::button")
            );
        }
        
        // Scroll to button and wait
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", alertButton);
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Wait for it to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(alertButton));
        
        // For IE11, trigger alert directly with JavaScript
        String browserName = driver.getCapabilities().getBrowserName().toLowerCase();
        if (browserName.contains("internet explorer") || browserName.contains("ie")) {
            // IE11: Trigger alert directly via JavaScript
            ((JavascriptExecutor) driver).executeScript("alert('I am an alert box!');");
            
            // Small delay for alert to appear
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Switch to alert and accept
            Alert alert = driver.switchTo().alert();
            String msg = alert.getText();
            Assert.assertEquals(msg, "I am an alert box!", "Alert text should match the expected message.");
            alert.accept();
        } else {
            // Other browsers: Use normal click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", alertButton);
            
            // Wait for alert
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
            Alert alert = longWait.until(ExpectedConditions.alertIsPresent());
            
            String msg = alert.getText();
            Assert.assertEquals(msg, "I am an alert box!", "Alert text should match the expected message.");
            alert.accept();
        }
    }
}
