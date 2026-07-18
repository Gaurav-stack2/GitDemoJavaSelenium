
@tag
Feature: Purchase the Order from Ecommerce Website

Background:
  Given I landed on Ecommerce Page

@Regression
  Scenario Outline: Positive Test of Submitting the order
    Given Logged in with username <name> and password <password>
    When I add the product <productName> to Cart
    And Checkout <productName> and submit the order
    Then Confirmation message is displayed on OrdersPage

    Examples:
      |name                         | password   | productName |
      | Gaurav.gaurav113@gmail.com  | Abcd1234  | ZARA COAT 3  |