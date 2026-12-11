package com.ecommerce.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import java.nio.file.Paths;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected String appUrl;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        System.out.println("=== [@BeforeSuite] Initializing Global Test Suite Resources ===");
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTest() {
        System.out.println("=== [@BeforeTest] Setting up Test Execution Context ===");
    }

    @Parameters({"browser", "headless"})
    @BeforeClass(alwaysRun = true)
    public void setUpClass(@Optional("chrome") String browser, @Optional("false") String headless) {
        System.out.println("=== [@BeforeClass] Launching Browser: " + browser + " ===");
        if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            ChromeOptions options = new ChromeOptions();
            if (Boolean.parseBoolean(headless)) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();

        appUrl = Paths.get("src/main/resources/webapp/app.html").toAbsolutePath().toUri().toString();
        driver.get(appUrl);
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        System.out.println("--- [@BeforeMethod] Starting Test Method ---");
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("--- [@AfterMethod] Completed Test Method ---");
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        System.out.println("=== [@AfterClass] Closing Browser ===");
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        System.out.println("=== [@AfterTest] Cleaning Test Context ===");
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        System.out.println("=== [@AfterSuite] Generating Final Suite Summary ===");
    }
}
