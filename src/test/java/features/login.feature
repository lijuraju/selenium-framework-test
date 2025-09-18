Feature: Login

  Scenario: Verify Successful login
    Given user launches the SauceDemo application
    When user login with username "standard_user" and password "secret_sauce"
    Then user should see the products page