@logged
Feature: User search and profile

  Scenario: Search for a user and open the profile
    When the user searches for the friend by name
    And the user opens the friend's profile from the results
    Then the friend's profile page is displayed

  @editProfile
  Scenario: Edit profile details from settings
    Given the user is on the settings page
    When the user updates the profile details:
      | First Name | Andrei  |
      | Last Name  | Popescu |
    Then the settings success message is displayed
    And the settings form keeps the new details
