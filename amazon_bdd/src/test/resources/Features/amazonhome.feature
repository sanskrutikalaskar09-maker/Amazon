Feature: Amazon Homepage Functionality

  Scenario: Verify that the Amazon homepage loads successfully
    Given I navigate to the Amazon homepage
    Then I should see the title containing "Amazon"
    
  Scenario: Verify that the Amazon logo is displayed
    Given I am on the Amazon homepage
    Then I should see the Amazon logo
    
  Scenario: Verify that the search bar is functional
    Given I am on the Amazon homepage
    When I enter "laptop" in the search bar
    And I click the search button
    Then I should see results related to "laptop"
    
  Scenario: Verify that the Sign In button is clickable
    Given I am on the Amazon homepage
    When I click the Sign In button
    Then I should be redirected to the login page
    
  Scenario: Verify that footer links are present
    Given I am on the Amazon homepage
    Then I should see the following links in the footer: "Privacy", "Terms of Service", "Careers"
    
  Scenario: Verify that a product can be added to the cart
    Given I am on the Amazon homepage
    When I search for "Smartphone"
    And I click on a product
    And I click "Add to Cart"
    Then I should see the cart count incremented
