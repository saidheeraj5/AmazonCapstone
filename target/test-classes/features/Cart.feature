Feature: Amazon Cart Module

Scenario: Add product to cart
Given User launches browser
When User enters "laptop" in search box
And User clicks search button
When User opens first product
And User adds product to cart
And Close browser

Scenario: Verify product added to cart successfully
Given User launches browser
When User enters "laptop" in search box
And User clicks search button
When User opens first product
And User adds product to cart
Then Verify product added to cart
And Close browser

Scenario: Remove product from cart
Given User launches browser
When User enters "laptop" in search box
And User clicks search button
When User opens first product
And User adds product to cart
And User removes product from cart
And Close browser

Scenario: Verify cart is empty after removal
Given User launches browser
When User enters "laptop" in search box
And User clicks search button
When User opens first product
And User adds product to cart
And User removes product from cart
Then Verify cart is empty
And Close browser
