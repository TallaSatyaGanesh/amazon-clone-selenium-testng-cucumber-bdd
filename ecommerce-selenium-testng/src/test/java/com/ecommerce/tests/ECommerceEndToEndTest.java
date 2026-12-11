package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.listeners.TestExecutionListener;
import com.ecommerce.pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

@Listeners(TestExecutionListener.class)
public class ECommerceEndToEndTest extends BaseTest {

    @BeforeGroups("e2e")
    public void beforeE2EGroups() {
        System.out.println(">>> [@BeforeGroups] Preparing End-to-End Shopping Flow <<<");
    }

    @AfterGroups("e2e")
    public void afterE2EGroups() {
        System.out.println(">>> [@AfterGroups] Finished End-to-End Shopping Flow <<<");
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] provideInvalidCredentials() {
        return new Object[][]{
                {"wrongUser", "ganesh123"},
                {"ganesh", "wrongPass"},
                {"", ""}
        };
    }

    @Test(priority = 1, dataProvider = "invalidCredentials", groups = {"smoke", "regression"})
    public void testInvalidLoginScenarios(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid username or password!",
                "Error message mismatch for invalid login");
    }

    @Test(priority = 2, groups = {"smoke", "e2e"})
    public void testValidLoginAndHomePage() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.login("ganesh", "ganesh123");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(homePage.getWelcomeMessage(), "Welcome, ganesh!", "Welcome banner mismatch");
        softAssert.assertTrue(homePage.isProductsNavDisplayed(), "Products nav link missing");
        softAssert.assertTrue(homePage.isOrdersNavDisplayed(), "Orders nav link missing");
        softAssert.assertAll();
    }

    @Test(priority = 3, dependsOnMethods = "testValidLoginAndHomePage", groups = {"regression", "e2e"})
    public void testCategorySelectSearchAndDetailsPage() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        ProductDetailsPage detailsPage = new ProductDetailsPage(driver);

        homePage.clickShopNow();

        productsPage.selectCategory("Accessories");
        Assert.assertEquals(productsPage.getSelectedCategory(), "Accessories");
        Assert.assertEquals(productsPage.getVisibleProductCount(), 2, "Accessories should have 2 items");

        productsPage.searchProduct("Keyboard");
        Assert.assertEquals(productsPage.getVisibleProductCount(), 1, "Search filter should return 1 product");

        productsPage.viewProductDetails(102);
        Assert.assertEquals(detailsPage.getProductTitle(), "Mechanical Gaming Keyboard");
        Assert.assertTrue(detailsPage.getProductPriceText().contains("$90"), "Price mismatch on details page");

        detailsPage.clickBackToProducts();
        productsPage.selectCategory("All");
        productsPage.searchProduct("");
        Assert.assertEquals(productsPage.getVisibleProductCount(), 4, "All 4 products should be visible");
    }

    @Test(priority = 4, dependsOnMethods = "testCategorySelectSearchAndDetailsPage",
          invocationCount = 2, groups = {"e2e"})
    public void testAddItemsToCart() {
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart(101);
        int badgeCount = Integer.parseInt(productsPage.getCartBadgeCount());
        Assert.assertTrue(badgeCount >= 1, "Cart badge count should increment");
    }

    @Test(priority = 5, dependsOnMethods = "testAddItemsToCart", groups = {"e2e"}, timeOut = 10000)
    public void testCartAndPlaceOrder() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        OrdersPage ordersPage = new OrdersPage(driver);

        homePage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Should have 2 items in cart");

        cartPage.removeFirstItem();
        Assert.assertEquals(cartPage.getTotalText(), "Total: $150");

        cartPage.placeOrder();
        Assert.assertTrue(cartPage.getConfirmationMessage().contains("ORD-1001"), "Order ID confirmation missing");

        homePage.goToOrders();
        String ordersText = ordersPage.getOrdersText();
        Assert.assertTrue(ordersText.contains("ORD-1001") && ordersText.contains("Confirmed"),
                "Placed order should appear on Orders page");
    }

    @Test(priority = 6, dependsOnGroups = "e2e", groups = {"smoke"})
    public void testProfileAndLogoutPage() {
        HomePage homePage = new HomePage(driver);
        ProfilePage profilePage = new ProfilePage(driver);
        LogoutPage logoutPage = new LogoutPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.goToProfile();
        Assert.assertTrue(profilePage.getLoggedInUserText().contains("ganesh"), "Profile username mismatch");

        homePage.clickLogout();
        Assert.assertEquals(logoutPage.getLogoutMessage(), "You have been safely logged out of ShopZone.");

        logoutPage.clickReturnToLogin();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should redirect back to Login Page");
    }

    @Test(priority = 7, expectedExceptions = NoSuchElementException.class, groups = {"regression"})
    public void testNonExistentElementThrowsException() {
        driver.findElement(By.id("non-existent-element-id")).click();
    }

    @Test(enabled = false, description = "Feature under development")
    public void testWishlistFeature() {
        Assert.fail("This test is disabled and will not execute.");
    }
}
