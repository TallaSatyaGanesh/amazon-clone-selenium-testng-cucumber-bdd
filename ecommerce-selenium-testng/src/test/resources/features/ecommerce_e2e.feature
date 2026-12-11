@ecommerce
Feature: Amazon.clone Multi-Page E-Commerce Shopping & Account Management
  As a customer on Amazon.clone
  I want to authenticate, browse and filter products, inspect product details, manage my shopping cart, place orders, and sign out
  So that I can complete my online shopping journey seamlessly

  Background:
    Given the user opens the Amazon clone application on the Login page

  @smoke @negative
  Scenario Outline: Unsuccessful login with invalid or empty credentials
    When the user enters username "<username>" and password "<password>" and clicks Sign in
    Then an authentication error message "Invalid username or password!" should be displayed

    Examples:
      | username  | password |
      | wrongUser | admin123 |
      | admin     | wrongPass |
      |           |          |

  @smoke @e2e
  Scenario: Complete End-to-End Shopping Flow across all 8 pages
    When the user enters username "admin" and password "admin123" and clicks Sign in
    Then the user should be redirected to the Home page with greeting "Welcome, admin!"
    And the navigation bar should display Products and Orders links

    When the user navigates to the Products catalog from the Home page
    And the user filters products by category "Accessories"
    Then the selected category should be "Accessories" with 2 visible products

    When the user searches for product "Keyboard"
    Then 1 product should be displayed in the catalog

    When the user opens the product details page for product ID 102
    Then the product details page should show title "Mechanical Gaming Keyboard" and price "$90"

    When the user navigates back to the Products catalog and resets filters to "All"
    Then all 4 products should be visible in the catalog

    When the user adds product ID 101 to the cart 2 times
    Then the shopping cart badge count should be "2"

    When the user opens the Shopping Cart page
    Then the cart should contain 2 items
    When the user removes the first item from the cart
    Then the cart total should update to "Total: $150"

    When the user proceeds to buy and places the order
    Then an order confirmation message containing "ORD-1001" should be displayed
    When the user navigates to the Orders page
    Then the Orders page should list order "ORD-1001" with status "Confirmed"

    When the user opens the Profile page
    Then the Profile page should display logged in user "admin"

    When the user signs out of the application
    Then the Logout page should display message "You have been safely logged out of ShopZone."
    When the user clicks Return to Login
    Then the Login page should be displayed again
