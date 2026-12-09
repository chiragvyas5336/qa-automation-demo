package com.chirag.demo;

import com.chirag.demo.pages.HomePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Sample Appium tests against the public ApiDemos sample app.
 * Demo only — no client code. These are example flows, not the 837
 * mobile cases from work (those are in a private company repo).
 */
public class ApiDemosTest extends BaseTest {

    @Test(description = "ApiDemos home screen shows the main menus")
    public void homeScreenShowsMainMenus() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isMenuVisible("Views"),
                "Views menu should be visible on the ApiDemos home screen");
        Assert.assertTrue(home.isMenuVisible("Text"),
                "Text menu should be visible on the ApiDemos home screen");
    }

    @Test(description = "Navigate to Views and open the Controls list")
    public void navigateToViewsControls() {
        HomePage home = new HomePage(driver);
        home.openMenu("Views");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement controls = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("Controls")));
        controls.click();

        // The Controls screen shows a "Light Theme" entry.
        Assert.assertTrue(wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.accessibilityId("1. Light Theme"))).isDisplayed());
    }

    @Test(description = "Type text into the LogTextBox demo field")
    public void typeIntoLogTextBox() {
        HomePage home = new HomePage(driver);
        home.openMenu("Text");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("LogTextBox"))).click();

        WebElement textBox = wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.className("android.widget.EditText")));
        textBox.sendKeys("Hello Appium");

        Assert.assertEquals(textBox.getText(), "Hello Appium");
    }
}
