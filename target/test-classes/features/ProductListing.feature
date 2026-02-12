Feature: Amazon Product Listing Module

  Background:
    Given User launches browser
    When User enters "laptop" in search box
    And User clicks search button

  Scenario: Verify product listing page displays multiple products
    Then Verify multiple products are displayed
    And Close browser

  Scenario: Apply price filter and verify filtered results
    When User applies price filter
    Then Verify filtered results are displayed
    And Close browser

  Scenario: Apply brand filter and verify filtered results
    When User applies brand filter
    Then Verify filtered results are displayed
    And Close browser

  Scenario: Clear applied filters and verify results reset
    When User clears all filters
    Then Verify multiple products are displayed
    And Close browser
