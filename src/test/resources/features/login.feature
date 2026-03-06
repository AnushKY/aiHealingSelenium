Feature: Login Feature

  Scenario: Successful Login
    Given User navigates to login page
    When User enters username "admin"
    And User enters password "admin123"
    And User clicks login
    Then User should be logged in