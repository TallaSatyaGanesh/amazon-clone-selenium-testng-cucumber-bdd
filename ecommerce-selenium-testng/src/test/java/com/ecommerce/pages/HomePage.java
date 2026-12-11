package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By welcomeMsg = By.id("welcome-msg");
    private final By shopNowBtn = By.id("home-shop-now-btn");
    private final By navProducts = By.id("nav-products");
    private final By navCart = By.id("nav-cart");
    private final By navOrders = By.id("nav-orders");
    private final By navProfile = By.id("nav-profile");
    private final By navLogout = By.id("nav-logout");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getWelcomeMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMsg)).getText();
    }

    public boolean isProductsNavDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navProducts)).isDisplayed();
    }

    public boolean isOrdersNavDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navOrders)).isDisplayed();
    }

    public void clickShopNow() {
        wait.until(ExpectedConditions.elementToBeClickable(shopNowBtn)).click();
    }

    public void goToProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(navProducts)).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(navCart)).click();
    }

    public void goToOrders() {
        wait.until(ExpectedConditions.elementToBeClickable(navOrders)).click();
    }

    public void goToProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(navProfile)).click();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(navLogout)).click();
    }
}
