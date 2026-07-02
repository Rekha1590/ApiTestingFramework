
Feature: user API

 @Test
Scenario:Verify login API

  Given User is on login page
  When User enters valid credentials
  Then User should login successfully


