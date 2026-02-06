package com.example.testmuai;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Scenario1_TitleSoftAssertTest extends BaseTest {

    @Test(timeOut = 20000)
    public void validateTitleWithSoftAssert() {
        String actualTitle = driver.getTitle();
        SoftAssert soft = new SoftAssert();
        // Use the actual title from the page
        soft.assertEquals(actualTitle, "Selenium Grid Online | Run Selenium Test On Cloud", "Title should match actual page title.");
        soft.assertAll();
    }
}
