package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By detailTitle = By.id("detail-title");
    private final By detailDesc = By.id("detail-desc");
    private final By detailPrice = By.id("detail-price");
    private final By addToCartBtn = By.id("detail-add-btn");
    private final By backToProductsLink = By.id("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailTitle)).getText();
    }

    public String getProductDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailDesc)).getText();
    }

    public String getProductPriceText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailPrice)).getText();
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }

    public void clickBackToProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(backToProductsLink)).click();
    }
}
