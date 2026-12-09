package com.chirag.demo.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * ApiDemos home screen.
 * Locators were found with Appium Inspector — see docs/appium-inspector-notes.md.
 */
public class HomePage {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public HomePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Tap a top-level menu item by its accessibility id (its visible text). */
    public void openMenu(String menuName) {
        WebElement item = wait.until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(menuName)));
        item.click();
    }

    public boolean isMenuVisible(String menuName) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.accessibilityId(menuName))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
