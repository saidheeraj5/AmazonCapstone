Feature: Amazon Home Page Module

  Background:
    Given User launches browser

  Scenario: Verify Amazon home page loads successfully
    Then Verify home page title is displayed
    And Close browser

  Scenario: Verify location selection popup handling
    Then Handle location popup if displayed
    And Close browser

  Scenario: Verify presence of search box on home page
    Then Verify search box is displayed
    And Close browser

  Scenario: Verify presence of category navigation menu
    Then Verify category navigation menu is displayed
    And Close browser

  Scenario: Verify presence of banners and deals section
    Then Verify banners and deals section is displayed
    And Close browser
