Feature: Read numbers from JSON
  As a developer who computes with values from JSON,
  I want to read JSON numbers as Java number types,
  so that I can use them without parsing text myself.

  @ACC-NR-01
  Scenario: A whole number is read as an int
    Given the JSON text "{\"count\":42}"
    When I read "count" as an int
    Then the result is 42

  @ACC-NR-02
  Scenario: A number larger than an int is read as a long
    Given the JSON text "{\"id\":3000000000}"
    When I read "id" as a long
    Then the result is 3000000000

  @ACC-NR-03
  Scenario: A decimal number is read as an exact BigDecimal
    Given the JSON text "{\"price\":19.99}"
    When I read "price" as a BigDecimal
    Then the result is exactly "19.99"
