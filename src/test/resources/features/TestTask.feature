Feature: Revalsys Testing Task

  Scenario: User orders a highest price mobile from demoblaze website
    Given The user launches the website
    When The user clicks on the "Phones" category
    Then The user collects all the item details to excel
    When The user clicks on the highest price product on the list
    And  The user adds the product to the cart
    And The user navigates to the "cart" page
    Then The user is on the cart page
    And  The user verifies the product on cart page
    And The user purchases the product
    Then the user view the order confirmation
    And  the user closes the browser