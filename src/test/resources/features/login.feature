Feature: Demo store login

  Scenario: Successful login
    Given the user opens the demo store login page
    When the user signs in with username "standard_user" and password "secret_sauce"
    Then the inventory page should be displayed
