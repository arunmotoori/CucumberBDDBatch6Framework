Feature: Login functionality
  
  @login	 @all @smoke @regression @validcreds 
  Scenario: Verify Login with valid credentials
    Given User navigates to Login page
    When User enters valid email and valid password into the fields
    And User clicks on Login button
    Then User should get logged in successfully
    And User should be taken to My Account page

  @login @all @regression @invalidcreds  
  Scenario: Verify Login with invalid credentials
    Given User navigates to Login page
    When User enters invalid email and invalid password into the fields
    And User clicks on Login button
    Then User should not get loggedin
    And User should get a proper warning message

  @login @all @regression @invalidemail 
  Scenario: Verify Login with invalid email and valid password
    Given User navigates to Login page
    When User enters invalid email and valid password into the fields
    And User clicks on Login button
    Then User should not get loggedin
    And User should get a proper warning message
 
  @login @all @invalidpass 
  Scenario: Verify Login with valid email and invalid password
    Given User navigates to Login page
    When User enters valid email and invalid password into the fields
    And User clicks on Login button
    Then User should not get loggedin
    And User should get a proper warning message
  
  @login @all @nocreds 
  Scenario: Verify Login without providing any credentials
    Given User navigates to Login page
    When User dont enter any credentials into the email and password fields
    And User clicks on Login button
    Then User should not get loggedin
    And User should get a proper warning message
