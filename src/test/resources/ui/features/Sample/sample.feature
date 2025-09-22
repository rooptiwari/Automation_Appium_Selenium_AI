#@web @SwagDemo
#Feature: Sample Demo for Login PASS/FAIL
#
## Pass test case scenario
#  Scenario: As a registered user, user should be able to logged in
#    Given I enter the value "standard_user" into the "usernameInput" on the "LoginPage"
#    And I enter the value "secret_sauce" into the "passwordInput" on the "LoginPage"
#    When I click the "loginButton" on the "LoginPage"
#    And  I click the "addToCart" on the "LoginPage"
#    And  I click the "goToCart" on the "LoginPage"
#    And  I click the "checkout" on the "LoginPage"
#    And  I enter the value "Sonali" into the "fName" on the "LoginPage"
#    And  I enter the value "Patel" into the "lName" on the "LoginPage"
#    And  I enter the value "201304" into the "postalCode" on the "LoginPage"
#    And  I click the "clickContinue" on the "LoginPage"
#    And  I scroll to element "clickFinish" on the "LoginPage"
#    And  I click the "clickFinish" on the "LoginPage"
#
##  Fail Test case Scenario
#  Scenario: As a locked user, user should not be logged in
#    Given I enter the value "secret_sauce1" into the "passwordInput1" on the "LoginPage"
#    When I click the "loginButton" on the "LoginPage"
