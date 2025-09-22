@SwaglabByAI
Feature: User_Login_Feature

  Scenario: User logs in with valid credentials
    When I enter the value "standard_user" into the "usernameInput" on the "mobileLoginPage"
    And I enter the value "secret_sauce" into the "passwordInput" on the "mobileLoginPage"
    And I click the "loginButton" on the "mobileLoginPage"
    Then I verify that text "PRODUCTS" is displayed in element "Title" on class "mobileLoginPage"

