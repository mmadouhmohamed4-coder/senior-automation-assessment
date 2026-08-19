@api
Feature: Postal-code location API
  The service should return reliable location data for supported country and postal-code pairs.

  Scenario Outline: Retrieve locations for valid postal codes
    When I request locations for country "<country>" and postal code "<postalCode>"
    Then the API status code should be 200
    And the response country should be "<expectedCountry>"
    And the response postal code should be "<postalCode>"
    And the response should contain at least one complete place
    And the response time should be below 5000 milliseconds

    Examples:
      | country | postalCode | expectedCountry |
      | us      | 90210      | United States   |
      | de      | 10115      | Germany         |
      | ca      | B2R        | Canada          |

  Scenario Outline: Reject unknown location requests
    When I request locations for country "<country>" and postal code "<postalCode>"
    Then the API status code should be 404

    Examples:
      | country | postalCode       |
      | us      | 00000            |
      | zz      | 90210            |
      | us      | definitely-wrong |

  Scenario: A repeated GET request is consistent
    When I request locations for country "us" and postal code "90210"
    And I repeat the same location request
    Then both successful responses should have the same location data
