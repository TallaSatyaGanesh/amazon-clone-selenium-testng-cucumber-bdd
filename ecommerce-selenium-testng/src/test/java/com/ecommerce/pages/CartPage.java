package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItemCards = By.cssSelector("#cart-items .card");
    private final By firstItemRemoveBtn = By.id("remove-0");
    private final By cartTotal = By.id("cart-total");
    private final By checkoutBtn = By.id("checkout-btn");
    private final By cartMsg = By.id("cart-msg");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getCartItemCount() {
        return driver.findElements(cartItemCards).size();
    }

    public void removeFirstItem() {
        wait.until(ExpectedConditions.elementToBeClickable(firstItemRemoveBtn)).click();
    }

    public String getTotalText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTotal)).getText();
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
    }

    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartMsg)).getText();
    }
}
