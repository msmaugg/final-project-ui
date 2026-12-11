@logged
Feature: Posting on the news feed

  Scenario Outline: Publish a new post
    Given the user is on the news feed
    When the user publishes the post "<message>"
    Then the post appears in the feed

    Examples:
      | message                     |
      | Hello from Selenide         |
      | Automated BDD test is alive |
