# Amazon.clone — Selenium WebDriver, TestNG, POM & Cucumber BDD Automation Framework

An end-to-end web test automation framework built using **Java 17**, **Selenium WebDriver 4**, **TestNG 7**, **Page Object Model (POM)**, and **Cucumber BDD 7 (Gherkin)** for an 8-page interactive E-Commerce web application (`app.html`).

---

## Tech Stack
* **Language:** Java 17
* **Build Tool:** Apache Maven
* **UI Automation:** Selenium WebDriver (`4.27.0`)
* **Test Framework:** TestNG (`7.10.2`)
* **BDD Framework:** Cucumber Java & Cucumber TestNG (`7.20.1`)
* **Design Pattern:** Page Object Model (POM)

---

## Project Structure

```text
ecommerce-selenium-testng/
├── pom.xml
├── testng.xml
├── README.md
└── src/
    ├── main/resources/webapp/
    │   └── app.html                                  # 8-page E-Commerce web application
    └── test/
        ├── resources/features/
        │   └── ecommerce_e2e.feature                 # Cucumber Gherkin feature file
        └── java/com/ecommerce/
            ├── base/
            │   └── BaseTest.java                     # WebDriver setup, lifecycle hooks & parameters
            ├── cucumber/
            │   ├── hooks/
            │   │   └── CucumberHooks.java            # Cucumber @Before/@After & failure screenshots
            │   ├── runners/
            │   │   └── CucumberTestRunner.java       # AbstractTestNGCucumberTests runner
            │   └── stepdefinitions/
            │       └── ECommerceStepDefinitions.java # Gherkin step definitions mapped to POM
            ├── listeners/
            │   └── TestExecutionListener.java        # Custom ITestListener for logging & screenshots
            ├── pages/                                # 8 Page Object Model (POM) classes
            │   ├── LoginPage.java
            │   ├── HomePage.java
            │   ├── ProductsPage.java
            │   ├── ProductDetailsPage.java
            │   ├── CartPage.java
            │   ├── OrdersPage.java
            │   ├── ProfilePage.java
            │   └── LogoutPage.java
            ├── tests/
            │   └── ECommerceEndToEndTest.java        # Full TestNG test suite
            └── utils/
                └── ScreenshotUtil.java               # TakesScreenshot utility on failure
