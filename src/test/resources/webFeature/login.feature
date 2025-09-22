@web
Feature: Sample Demo for Login PASS/FAIL

# Pass test case scenario
  Scenario: As a registered user should be able to logged in
    Given I enter the value "standard_user" into the "usernameInput" on the "SauceLabsDemo"
    And I enter the value "secret_sauce" into the "passwordInput" on the "SauceLabsDemo"
    When I click the "loginButton" on the "SauceLabsDemo"

    And  I click the "addToCart" on the "SauceLabsDemo"
    And  I click the "goToCart" on the "SauceLabsDemo"
    And  I click the "checkout" on the "SauceLabsDemo"
    And  I enter the value "Sonali" into the "fName" on the "SauceLabsDemo"
    And  I enter the value "Patel" into the "lName" on the "SauceLabsDemo"
    And  I enter the value "201304" into the "postalCode" on the "SauceLabsDemo"
    And  I click the "clickContinue" on the "SauceLabsDemo"
    And  I scroll to element "clickFinish" on the "SauceLabsDemo"
    And  I click the "clickFinish" on the "SauceLabsDemo"
