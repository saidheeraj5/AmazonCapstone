Feature: Amazon Product Details Module

Scenario: Navigate to product details page
  Given User launches browser
  When User enters "laptop" in search box
  And User clicks search button
  When User clicks first product
  Then Verify product details page is opened
  And Close browser

Scenario: Verify product title is displayed
  Given User launches browser
  When User enters "laptop" in search box
  And User clicks search button
  When User clicks first product
  Then Verify product title is displayed
  And Close browser

Scenario: Verify product price is displayed
  Given User launches browser
  When User enters "laptop" in search box
  And User clicks search button
  When User clicks first product
  Then Verify product price is displayed
  And Close browser

Scenario: Verify product images are displayed
  Given User launches browser
  When User enters "laptop" in search box
  And User clicks search button
  When User clicks first product
  Then Verify product images are displayed
  And Close browser

Scenario: Verify product description section is visible
  Given User launches browser
  When User enters "laptop" in search box
  And User clicks search button
  When User clicks first product
  Then Verify product description is displayed
  And Close browser
