
package com.example.testmuai;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class Scenario2_CheckboxDemoTest extends BaseTest {

    @Test(timeOut = 20000)
    public void checkboxSelectAndUnselect() {
        driver.findElement(By.linkText("Checkbox Demo")).click();

        // Wait for routing and page load
        wait.until(ExpectedConditions.urlContains("/checkbox-demo"));
        waitUntilDomReady();

        // Wait a bit for dynamic content
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Find all checkboxes on the page and use the first one
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertTrue(checkboxes.size() > 0, "At least one checkbox should be present on the page");

        WebElement singleCheckbox = checkboxes.get(0);

        // Scroll to element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", singleCheckbox);

        // Wait for it to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(singleCheckbox));

        // Select → verify (using JavaScript click to avoid interception)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", singleCheckbox);
        Assert.assertTrue(singleCheckbox.isSelected(), "Checkbox should be selected after first click.");

        // Unselect → verify
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", singleCheckbox);
        Assert.assertFalse(singleCheckbox.isSelected(), "Checkbox should be unselected after second click.");
    }
}
