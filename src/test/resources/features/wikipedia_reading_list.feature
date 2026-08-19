@mobile
Feature: Wikipedia reading lists
  As a reader, I want to manage a saved article without creating duplicates.

  Background:
    Given the Wikipedia application is ready

  Scenario Outline: Save an article once and remove it from a new reading list
    When I search for the article "<article>"
    And I open the matching article
    And I save it to a uniquely named new reading list
    Then the article "<article>" should appear exactly once in the reading list
    When I try to save the same article to that reading list again
    Then the article "<article>" should still appear exactly once in the reading list
    When I remove the article "<article>" from the reading list
    Then the article "<article>" should no longer appear in the reading list

    Examples:
      | article                |
      | Artificial intelligence |
