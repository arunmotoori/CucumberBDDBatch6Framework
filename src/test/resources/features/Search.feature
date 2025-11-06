Feature: Search functionality

  @search @all @smoke @regression @existingproduct
  Scenario: Verify searching with existing product
    Given User is on the Home page
    When User enters existing product into the Search box field
    And User clicks on Search button
    Then Product should be displayed in the search results
  
  @search @all @regression @nonexistingproduct
  Scenario: Verify searching with a non existing product
    Given User is on the Home page
    When User enters non existing product into the Search box field
    And User clicks on Search button
    Then Proper message should be displayed in the search results

  @search @all @noproduct
  Scenario: Verify searching without providing any product
    Given User is on the Home page
    When User doesnt enter any product into the Search box field
    And User clicks on Search button
    Then Proper message should be displayed in the search results
