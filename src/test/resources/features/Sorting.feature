Feature: Amazon Sorting Module

  Background:
    Given User launches browser
    When User enters "laptop" in search box
    And User clicks search button

  Scenario: Sort products by Price Low to High
    When User sorts products by Price Low to High
    Then Verify sorted results are displayed
    And Close browser

  Scenario: Sort products by Customer Review
    When User sorts products by Customer Review
    Then Verify sorted results are displayed
    And Close browser

  Scenario: Verify sorting reflects correctly in product list
    When User sorts products by Price Low to High
    Then Verify sorted results are displayed
    And Close browser
