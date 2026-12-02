Feature: Reject malformed JSON
  As a developer who reads JSON from other systems,
  I want the parser to reject text that is not valid JSON,
  so that bad input does not enter my program unnoticed.

  @ACC-JP-01
  Scenario: A missing closing brace is reported with its position
    Given the JSON text "{\"a\":1"
    When I parse the text as a JSON object
    Then parsing fails with a message that contains "at 6"

  @ACC-JP-02
  Scenario: Strict mode rejects a single quoted string
    Given the JSON text "{'a':'b'}"
    When I parse the text as a JSON object in strict mode
    Then parsing fails with a message that contains "Single quoted strings are not allowed"

  @ACC-JP-03
  Scenario: Strict mode rejects a unicode escape that is not 4 hexadecimal digits
    Given the JSON text "[\"\u-001\"]"
    When I parse the text as a JSON array in strict mode
    Then parsing fails with a message that contains "4 digit hexadecimal number"
