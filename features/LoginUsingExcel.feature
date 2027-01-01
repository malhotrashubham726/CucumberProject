Feature: Login Scenario

  Background: Common steps to be executed
    Given Navigate to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"

  Scenario: Test Positive Scenario
    When User enters valid credentials from Excel and validates the login result

  Scenario: Test Negative Scenario
    When User enters invalid credentials from Excel and validates the login result
