Feature:
Purchase the order from ecommerce website

  Background:
    Given The user laned on the ecommercesite

  @Regress
  Scenario Outline:
    Given The user logged in with <username> and <password>
    When The user adds <productName> to the cart
    And checkout the <productName> and submit the order
    Then "Thankyou for the order." message is displayed on Confirmationpage

    Examples:
      | username      | password  | productName     |
      | abc@gmail.com | Roopa@123 | ADIDAS ORIGINAL |
