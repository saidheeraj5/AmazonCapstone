Feature: Amazon Search Module

  Background:
    Given User launches browser

  Scenario: Search for a product using valid keyword
    When User enters "mobile" in search box
    And User clicks search button
    And Close browser

  Scenario: Search for a product using invalid keyword
    When User enters "abcdxyz123" in search box
    And User clicks search button
    And Close browser

  Scenario: Search for a product using special characters
    When User enters "@@@###" in search box
    And User clicks search button
    And Close browser

  Scenario: Verify search results page is displayed
    When User enters "laptop" in search box
    And User clicks search button
    Then Verify search results page is displayed
    And Close browser

  Scenario: Verify products are listed based on search keyword
    When User enters "headphones" in search box
    And User clicks search button
    Then Verify products are listed
    And Close browser
