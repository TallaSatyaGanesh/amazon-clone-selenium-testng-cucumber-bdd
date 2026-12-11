package com.ecommerce.cucumber.hooks;

import com.ecommerce.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class CucumberHooks {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    @Before(order = 1)
    public void setUpScenario(Scenario scenario) {
        System.out.println("=== [CUCUMBER @Before] Starting Scenario: " + scenario.getName() + " ===");
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();
    }

    @After(order = 1)
    public void tearDownScenario(Scenario scenario) {
        if (scenario.isFailed() && driver != null) {
            String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            String path = ScreenshotUtil.captureScreenshot(driver, "BDD_" + safeName);
            System.err.println("[CUCUMBER @After] Scenario Failed! Screenshot saved at: " + path);
        }
        System.out.println("=== [CUCUMBER @After] Finished Scenario: " + scenario.getName() +
                " | Status: " + scenario.getStatus() + " ===");
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
