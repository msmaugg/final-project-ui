Feature: Login

  Background:
    Given the user is on the login page

  Scenario: Successful login with a valid account
    When the user logs in with valid credentials
    Then the news feed is displayed

  Scenario Outline: Failed login - <case>
    When the user logs in with email "<email>" and password "<password>"
    Then the login error message is displayed

    Examples:
      | case           | email                  | password   |
      | unknown email  | asd@asd.com            | asdxcvxcva |
      | wrong password | smau.madalin@yahoo.com | asdzxcasda |
      | empty password | smau.madalin@yahoo.com |            |
