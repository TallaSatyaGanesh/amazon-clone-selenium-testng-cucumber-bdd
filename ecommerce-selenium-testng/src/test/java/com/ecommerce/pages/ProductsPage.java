package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By categoryDropdown = By.id("category-select");
    private final By searchBox = By.id("search-box");
    private final By productCards = By.cssSelector("#product-list .card");
    private final By cartBadge = By.id("cart-badge");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectCategory(String visibleCategoryText) {
        WebElement dropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(categoryDropdown));
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(visibleCategoryText);
    }

    public String getSelectedCategory() {
        Select select = new Select(driver.findElement(categoryDropdown));
        return select.getFirstSelectedOption().getText();
    }

    public void searchProduct(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.BACK_SPACE);
        if (!keyword.isEmpty()) {
            input.sendKeys(keyword);
        }
    }

    public int getVisibleProductCount() {
        return driver.findElements(productCards).size();
    }

    public void viewProductDetails(int productId) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("view-" + productId))).click();
    }

    public void addProductToCart(int productId) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-" + productId))).click();
    }

    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }
}
