Feature: User API Testing

  Scenario: Get user details
    Given User sends GET request for product with id 1
    Then Response status should be 200
    And Response should contain "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops"