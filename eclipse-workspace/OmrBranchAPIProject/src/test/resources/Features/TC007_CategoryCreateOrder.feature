@Regression

Feature: Create Order from Category Selection via API

  This feature validates the complete flow of selecting a product from a category,
  adding it to the cart, managing address, and successfully placing an order.
  
  
  @Login
  Scenario: Get User logtoken from login endpoint
    Given User adds required login headers
    When User adds basic authentication for login
    And User sends "POST" request to the login endpoint
    Then User should verify the status code is 200
    And User should verify the login response body contains firstName "Shubham" and save the logtoken


  @cart @clear
  Scenario: Verify cart is already empty
    Given User sets bearer authorization for ClearCart endpoint
    When User sends "GET" request to the ClearCart endpoint
    Then Verify the response status code is 400
    And Verify the response message is "Cart has been cleared."

  @category @fetch
  Scenario: Get Category List and Save Grocery > Fruit & Nuts Subcategory
    Given User sets headers for CategoryList
    When User sends "GET" request to the CategoryList endpoint
    Then Verify the response status code is 200
    And User should verify the category response message is "OK"
    And User saves the category ID for main category "Grocery" and subcategory "Fruit & Nuts"

  @product @fetch
  Scenario: Get Product List for selected category
    Given User sets headers for ProductList
    When User sets request body with category ID and page no "0"
    And User sends "POST" request to the ProductList endpoint
    Then Verify the response status code is 200
    And Verify the response contains product "Happilo 100% Natural Premium California Almonds | Premium Badam Giri"
    And Save the variant ID with specification "500 g"

  @cart @add
  Scenario: Add product to cart
    Given User sets bearer authorization for AddToCart endpoint
    When User sets request body using saved variant ID
    And User sends "POST" request to the AddToCart endpoint
    Then Verify the response status code is 200
    And Verify the response message is "Product added in cart"

  @cart @get
  Scenario: Retrieve cart and save cart ID
    Given User sets bearer authorization for GetCart endpoint
    When User sends "GET" request to the GetCart endpoint
    Then Verify the response status code is 200
    And Verify the response message is "OK"
    And Save the cart ID

  @address @add
  Scenario Outline: Add new address for order
    Given User sets bearer authorization for Address endpoint
    When User sets request body to add address "<first_name>", "<last_name>", "<mobile>", "<apartment>", "<state>", "<city>", "<country>", "<zipcode>", "<address>", "<address_type>"
    And User sends "POST" request to the AddUserAddress endpoint
    Then Verify the response status code is 200
    And Verify the response message is "Address added successfully"
    And Save the address ID

    Examples:
      | first_name | last_name | mobile     | apartment | state     | city    | country | zipcode | address          | address_type |
      | John       | Doe       | 9876543210 | Apt 102   | TamilNadu | Chennai | India   | 600001  | 12 New Avenue Rd | Home         |

  @address @set
  Scenario: Set address for the cart
    Given User sets bearer authorization for SetAddress endpoint
    When User sets request body with saved address ID and cart ID
    And User sends "POST" request to the SetAddress endpoint
    Then Verify the response status code is 200
    And Verify the response message is "Cart updated successfully"

  @order @create
  Scenario Outline: Place order using payment details
    Given User sets bearer authorization for CreateOrder endpoint
    When User sets request body to create order with "<Select card>", "<CardNo>", "<CardName>", "<Month>", "<Year>", "<CVV>"
    And User sends "POST" request to the CreateOrder endpoint
    Then Verify the response status code is 200
    And Verify the response message is "Order created successfully" and save the order id

    Examples:
      | Select card | CardNo           | CardName  | Month | Year | CVV |
      | Visa        | 5555555555552222 | John Doe  | March | 2024 | 123 |
