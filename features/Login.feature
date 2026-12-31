Feature: Login Feature

  Background: Common Steps to be executed
    Given Navigate to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"

  @functional @sanity
  Scenario Outline: Test Positive Scenario
    When User enters Username "<username>"
    And user enters Password "<password>"
    And Click on Login Button
    Then Login gets successful and Dashboard page loaded
    And Click on Logout
    And Login Page should be visible

    Examples:
    | username | password |
    | Admin | admin123 |

  @sanity
  Scenario Outline: Test Negative Scenario
    When User enters Username "<username>"
    And user enters Password "<password>"
    And Click on Login Button
    Then Login gets failed

    Examples:
    | username | password |
    | Admin3i  | adminPass |
    |  |  |

  Scenario: Test Empty Login
    When User enters Username ""
    And user enters Password ""
    And Click on Login Button
    Then Login gets failed

  Scenario: Test Failure Scenario1
    When User enters Username "Admin"
    And user enters Password "admin123"
    And Click on Login Button
    Then Login gets failed

  Scenario: Test Failure Scenario2
    When User enters Username "Admin3i"
    And user enters Password "adminPass"
    And Click on Login Button
    Then Login gets successful and Dashboard page loaded
    And Click on Logout
