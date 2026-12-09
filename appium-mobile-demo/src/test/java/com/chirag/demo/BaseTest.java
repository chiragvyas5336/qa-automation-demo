package com.chirag.demo;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Base test — driver setup and teardown for the public ApiDemos sample app.
 *
 * Prerequisites (see README.md):
 *  - Appium server running on http://127.0.0.1:4723
 *  - Android emulator/device with ApiDemos installed
 *    (package io.appium.android.apis, activity .ApiDemos)
 *  - No app binary is included in this repo.
 */
public class BaseTest {

    protected AppiumDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                // Change this to match your emulator/device name (see `adb devices`).
                .setDeviceName(System.getProperty("deviceName", "Pixel_7_API_34"))
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                // Public sample app — not a client app.
                .setAppPackage("io.appium.android.apis")
                .setAppActivity(".ApiDemos")
                .setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
