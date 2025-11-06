Feature: Register Account Functionality

  @register @all @smoke @regression @mandatory 
  Scenario: Verify Registering Account using mandatory fields
    Given User navigates to Register Account page
    When User enters below fields
      | firstName | Arun       |
      | lastName  | Motoori    |
      | telephone | 1234567890 |
      | password  | 12345      |
    And User selects Privacy Policy field
    And User clicks on Continue button
    Then User should get logged in
    And User should be navigated to Account Success page

  @register @all @regression @allfields
  Scenario: Verify Registering Account by filling all the fields
    Given User navigates to Register Account page
    When User enters below fields
      | firstName | Arun       |
      | lastName  | Motoori    |
      | telephone | 1234567890 |
      | password  | 12345      |
    And User selects Yes option for Newsletter
    And User selects Privacy Policy field
    And User clicks on Continue button
    Then User should get logged in
    And User should be navigated to Account Success page

  
