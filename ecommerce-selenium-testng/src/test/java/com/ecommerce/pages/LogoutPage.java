package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By logoutMsg = By.id("logout-msg");
    private final By reloginBtn = By.id("relogin-btn");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getLogoutMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutMsg)).getText();
    }

    public void clickReturnToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(reloginBtn)).click();
    }
}
