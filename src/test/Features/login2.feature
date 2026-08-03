Feature: Testing facebook functionality for posting data
  Scenario: Post a message on user wall
    Given  User should be logged in and present on his wall
    When I type the message in text box
    And Click on post button
    Then the message should get posted
