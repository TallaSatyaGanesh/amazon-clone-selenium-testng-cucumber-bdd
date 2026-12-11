# Amazon.clone — Selenium + TestNG + Page Object Model + Cucumber BDD

## Complete Architecture
This project integrates **Selenium WebDriver 4**, **TestNG 7**, **Page Object Model (POM)**, and **Cucumber BDD 7**:

1. **Web Application (`src/main/resources/webapp/app.html`)**
   - 8 interactive pages (`Login`, `Home`, `Products`, `Product Details`, `Cart`, `Orders`, `Profile`, `Logout`)
   - Default credentials: `admin` / `admin123` (plus custom account registration)
2. **Page Object Model (`src/test/java/com/ecommerce/pages/`)**
   - 8 Page classes (`LoginPage`, `HomePage`, `ProductsPage`, `ProductDetailsPage`, `CartPage`, `OrdersPage`, `ProfilePage`, `LogoutPage`) with `WebDriverWait` and `Select`.
3. **Cucumber BDD Layer**
   - Feature File: `src/test/resources/features/ecommerce_e2e.feature` (`Background`, `Scenario Outline`, `Examples`, `Given/When/Then/And`, `@smoke`, `@negative`, `@e2e`)
   - Hooks: `src/test/java/com/ecommerce/cucumber/hooks/CucumberHooks.java` (`@Before`, `@After` + failure screenshots)
   - Step Definitions: `src/test/java/com/ecommerce/cucumber/stepdefinitions/ECommerceStepDefinitions.java`
   - TestNG Cucumber Runner: `src/test/java/com/ecommerce/cucumber/runners/CucumberTestRunner.java` (`AbstractTestNGCucumberTests`, `@CucumberOptions`, HTML & JSON reports)
4. **Classic TestNG Suite (`src/test/java/com/ecommerce/tests/ECommerceEndToEndTest.java`)**
   - Retains all TestNG lifecycle annotations (`@BeforeSuite`..`@AfterSuite`), `@DataProvider`, `@Parameters`, `priority`, `groups`, `dependsOnMethods`, `dependsOnGroups`, `invocationCount`, `expectedExceptions`, `SoftAssert`, and `ITestListener`.

## How to Run
- **Run Both Cucumber BDD + TestNG Suites:** Right-click `testng.xml` -> **Run** (or run `mvn test`).
- **Run Only Cucumber BDD Scenarios:** Right-click `CucumberTestRunner.java` (or `ecommerce_e2e.feature`) -> **Run**.
- **View Cucumber HTML Report:** Open `target/cucumber-reports/cucumber.html` after execution.
