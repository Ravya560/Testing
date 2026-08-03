Feature: BBC News navigation and validation of News Link
  Scenario: Open BBC and Click on News
    Given I open BBC homepage
    When I click on the News Link
    Then I should see "News" in the page title