@tag
Feature: Purchase the order from Ecommerce Website
  
  
  Background:
  //executes before each scanerio
Given I landed on ECommerce Website

  @tag2
  Scenario Outline: Positive Test of Submitting the order
    Given Logged in with username <name> and password <password>
    When I add product <productName> to Cart
    And Checkout product <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

    Examples:
      | name                  | password      | productName |
      | tee@yopmail.com | Test@123   | ZARA COAT 3 |
      
   #one feature can have multiple scanerios, 