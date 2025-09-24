@tag
Feature: Error validation
  

  @tag2
  Scenario Outline: Error validation testing
    Given I landed on ECommerce Website
    Given Logged in with username <name> and password <password>
    When I add product <productName> to Cart
    And Checkout product <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

    Examples:
      | name                  | password      | productName |
      | tee@yopmail.com | Test@123   | ZARA COAT 3 |
      
   #one feature can have multiple scanerios, 