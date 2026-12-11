package com.ecommerce.cucumber.stepdefinitions;

import com.ecommerce.cucumber.hooks.CucumberHooks;
import com.ecommerce.pages.*;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.nio.file.Paths;

public class ECommerceStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProductsPage productsPage;
    private ProductDetailsPage detailsPage;
    private CartPage cartPage;
    private OrdersPage ordersPage;
    private ProfilePage profilePage;
    private LogoutPage logoutPage;

    private void initPages() {
        this.driver = CucumberHooks.getDriver();
        this.loginPage = new LoginPage(driver);
        this.homePage = new HomePage(driver);
        this.productsPage = new ProductsPage(driver);
        this.detailsPage = new ProductDetailsPage(driver);
        this.cartPage = new CartPage(driver);
        this.ordersPage = new OrdersPage(driver);
        this.profilePage = new ProfilePage(driver);
        this.logoutPage = new LogoutPage(driver);
    }

    @Given("the user opens the Amazon clone application on the Login page")
    public void theUserOpensTheAmazonCloneApplicationOnTheLoginPage() {
        initPages();
        String appUrl = Paths.get("src/main/resources/webapp/app.html").toAbsolutePath().toUri().toString();
        driver.get(appUrl);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
    }

    @When("the user enters username {string} and password {string} and clicks Sign in")
    public void theUserEntersUsernameAndPasswordAndClicksSignIn(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("an authentication error message {string} should be displayed")
    public void anAuthenticationErrorMessageShouldBeDisplayed(String expectedError) {
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Login error message mismatch");
    }

    @Then("the user should be redirected to the Home page with greeting {string}")
    public void theUserShouldBeRedirectedToTheHomePageWithGreeting(String expectedGreeting) {
        Assert.assertEquals(homePage.getWelcomeMessage(), expectedGreeting, "Home welcome greeting mismatch");
    }

    @And("the navigation bar should display Products and Orders links")
    public void theNavigationBarShouldDisplayProductsAndOrdersLinks() {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(homePage.isProductsNavDisplayed(), "Products nav link missing");
        softAssert.assertTrue(homePage.isOrdersNavDisplayed(), "Orders nav link missing");
        softAssert.assertAll();
    }

    @When("the user navigates to the Products catalog from the Home page")
    public void theUserNavigatesToTheProductsCatalogFromTheHomePage() {
        homePage.clickShopNow();
    }

    @And("the user filters products by category {string}")
    public void theUserFiltersProductsByCategory(String category) {
        productsPage.selectCategory(category);
    }

    @Then("the selected category should be {string} with {int} visible products")
    public void theSelectedCategoryShouldBeWithVisibleProducts(String expectedCategory, int expectedCount) {
        Assert.assertEquals(productsPage.getSelectedCategory(), expectedCategory);
        Assert.assertEquals(productsPage.getVisibleProductCount(), expectedCount);
    }

    @When("the user searches for product {string}")
    public void theUserSearchesForProduct(String keyword) {
        productsPage.searchProduct(keyword);
    }

    @Then("{int} product should be displayed in the catalog")
    public void productShouldBeDisplayedInTheCatalog(int expectedCount) {
        Assert.assertEquals(productsPage.getVisibleProductCount(), expectedCount);
    }

    @When("the user opens the product details page for product ID {int}")
    public void theUserOpensTheProductDetailsPageForProductID(int productId) {
        productsPage.viewProductDetails(productId);
    }

    @Then("the product details page should show title {string} and price {string}")
    public void theProductDetailsPageShouldShowTitleAndPrice(String expectedTitle, String expectedPrice) {
        Assert.assertEquals(detailsPage.getProductTitle(), expectedTitle);
        Assert.assertTrue(detailsPage.getProductPriceText().contains(expectedPrice));
    }

    @When("the user navigates back to the Products catalog and resets filters to {string}")
    public void theUserNavigatesBackToTheProductsCatalogAndResetsFiltersTo(String category) {
        detailsPage.clickBackToProducts();
        productsPage.selectCategory(category);
        productsPage.searchProduct("");
    }

    @Then("all {int} products should be visible in the catalog")
    public void allProductsShouldBeVisibleInTheCatalog(int expectedCount) {
        Assert.assertEquals(productsPage.getVisibleProductCount(), expectedCount);
    }

    @When("the user adds product ID {int} to the cart {int} times")
    public void theUserAddsProductIDToTheCartTimes(int productId, int times) {
        for (int i = 0; i < times; i++) {
            productsPage.addProductToCart(productId);
        }
    }

    @Then("the shopping cart badge count should be {string}")
    public void theShoppingCartBadgeCountShouldBe(String expectedCount) {
        Assert.assertEquals(productsPage.getCartBadgeCount(), expectedCount);
    }

    @When("the user opens the Shopping Cart page")
    public void theUserOpensTheShoppingCartPage() {
        homePage.goToCart();
    }

    @Then("the cart should contain {int} items")
    public void theCartShouldContainItems(int expectedItems) {
        Assert.assertEquals(cartPage.getCartItemCount(), expectedItems);
    }

    @When("the user removes the first item from the cart")
    public void theUserRemovesTheFirstItemFromTheCart() {
        cartPage.removeFirstItem();
    }

    @Then("the cart total should update to {string}")
    public void theCartTotalShouldUpdateTo(String expectedTotal) {
        Assert.assertEquals(cartPage.getTotalText(), expectedTotal);
    }

    @When("the user proceeds to buy and places the order")
    public void theUserProceedsToBuyAndPlacesTheOrder() {
        cartPage.placeOrder();
    }

    @Then("an order confirmation message containing {string} should be displayed")
    public void anOrderConfirmationMessageContainingShouldBeDisplayed(String expectedOrderId) {
        Assert.assertTrue(cartPage.getConfirmationMessage().contains(expectedOrderId));
    }

    @When("the user navigates to the Orders page")
    public void theUserNavigatesToTheOrdersPage() {
        homePage.goToOrders();
    }

    @Then("the Orders page should list order {string} with status {string}")
    public void theOrdersPageShouldListOrderWithStatus(String orderId, String status) {
        String ordersText = ordersPage.getOrdersText();
        Assert.assertTrue(ordersText.contains(orderId) && ordersText.contains(status),
                "Expected order " + orderId + " with status " + status);
    }

    @When("the user opens the Profile page")
    public void theUserOpensTheProfilePage() {
        homePage.goToProfile();
    }

    @Then("the Profile page should display logged in user {string}")
    public void theProfilePageShouldDisplayLoggedInUser(String expectedUser) {
        Assert.assertTrue(profilePage.getLoggedInUserText().contains(expectedUser));
    }

    @When("the user signs out of the application")
    public void theUserSignsOutOfTheApplication() {
        homePage.clickLogout();
    }

    @Then("the Logout page should display message {string}")
    public void theLogoutPageShouldDisplayMessage(String expectedMsg) {
        Assert.assertEquals(logoutPage.getLogoutMessage(), expectedMsg);
    }

    @When("the user clicks Return to Login")
    public void theUserClicksReturnToLogin() {
        logoutPage.clickReturnToLogin();
    }

    @Then("the Login page should be displayed again")
    public void theLoginPageShouldBeDisplayedAgain() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
    }
}
