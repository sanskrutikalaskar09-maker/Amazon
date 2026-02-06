Feature: Amazon Shopping Flow

  Scenario: User searches for a phone, applies filters, adds products to cart, and logs in with invalid credentials
    Given the user opens the browser and navigates to Amazon
    When the user searches for a phone
    And applies filters for price range and brands
    And selects the first two products
    And adds the products to the cart
    Then the user proceeds to the cart and continues to buy
    When the user enters invalid login credentials
    Then an error message should be displayed
    
     
