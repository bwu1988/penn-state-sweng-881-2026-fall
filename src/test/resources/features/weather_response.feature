Feature: Read a weather API response with JSON-java
  As a developer of a weather app,
  I want to parse the JSON response of a weather API into a JSONObject,
  so that I can show the current weather to my users.

  @ACC-WR-01
  Scenario: Read the current weather
    Given the weather API returns the response:
      """
      {"city": "Pittsburgh", "temperature": 12.5, "humidity": 60,
       "condition": "Cloudy", "windSpeed": 8.3}
      """
    When the developer parses the response into a JSONObject
    Then "city" should be the string "Pittsburgh"
    And "temperature" should be the decimal 12.5
    And "humidity" should be the number 60
    And "condition" should be the string "Cloudy"
    And "windSpeed" should be the decimal 8.3

  @ACC-WR-02
  Scenario: Detect a field the API did not send
    Given the weather API returns the response:
      """
      {"city": "Pittsburgh", "temperature": 12.5, "humidity": 60,
       "condition": "Cloudy"}
      """
    When the developer parses the response into a JSONObject
    Then the response should have no "windSpeed" field
    And "temperature" should be the decimal 12.5

  @ACC-WR-03
  Scenario: Detect a field the API sent as null
    Given the weather API returns the response:
      """
      {"city": "Pittsburgh", "temperature": 12.5, "humidity": 60,
       "condition": "Cloudy", "windSpeed": null}
      """
    When the developer parses the response into a JSONObject
    Then "windSpeed" should be null
    And "condition" should be the string "Cloudy"

  @ACC-WR-04
  Scenario: Read the error for an unknown city
    Given the weather API returns the response:
      """
      {"code": 400, "error": "City not found"}
      """
    When the developer parses the response into a JSONObject
    Then "code" should be the number 400
    And "error" should be the string "City not found"
    And the response should have no "temperature" field

  @ACC-WR-05
  Scenario: Read the error for a rate limit
    Given the weather API returns the response:
      """
      {"code": 429, "error": "Rate limit exceeded"}
      """
    When the developer parses the response into a JSONObject
    Then "code" should be the number 429
    And "error" should be the string "Rate limit exceeded"
    And the response should have no "temperature" field
