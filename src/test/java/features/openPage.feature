Feature: LivingModule test
  # Author: Simona Nedel
  # Description: Tests for the Living Module of the website UrbanLadder
  # https://www.urbanladder.com/

  Background:
    Given user opens Urban Ladder homepage
    And user accepts cookies

  Scenario: Open Bedroom section
    When user clicks page "Bedroom"
    Then Bedroom page is displayed

  Scenario: Navigate to Help
   When I click on page "Help"
   Then the page Help is displayed