Feature: Login Check

  Scenario: ValidLogin
    Given user is on Login page
    When user enters username "student" and password "Password123"
    And user clicks on Submit button
    Then user is navigated to a new page
