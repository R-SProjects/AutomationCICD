Feature:
Error validations tests on  ecommerce website

  Background:
    Given The user laned on the ecommercesite

  @Error
  Scenario Outline:
    Given The user logged in with <username> and <password>
    Then "Incorrect email or password." message is displayed on loginpage

    Examples:
      | username      | password   | productName     |
      | abc@gmail.com | Roodpa@123 | ADIDAS ORIGINAL |
