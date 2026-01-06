Feature: String Calculator

  This is a feature with step definitions and production code implementation.

  As a calculator user,
  I want to perform calculations using Strings with separations or new lines
  So that I can evaluate the sum of numbers without using mathematical expressions.

  Scenario: Successful evaluation of an empty expression
    Given the String Calculator is initialized
    When I input the string ""
    Then the result should be 0

  Scenario: Successful evaluation of a single number expression
    Given the String Calculator is initialized
    When I input the string "1"
    Then the result should be 1

  Scenario: Successful evaluation of two numbers expression
    Given the String Calculator is initialized
    When I input the string "1,2"
    Then the result should be 3

  Scenario: Successful evaluation of unknown numbers expression
    Given the String Calculator is initialized
    When I input the string "1,2,3,4"
    Then the result should be 10

  Scenario: Successful evaluation of newline numbers expression
    Given the String Calculator is initialized
    When I input the string "1\n2,3,4"
    Then the result should be 10

  Scenario: Successful evaluation with custom delimiter
    Given the String Calculator is initialized
    When I input the string "//;\n1;2;3"
    Then the result should be 6

  Scenario: Successful evaluation with another custom delimiter
    Given the String Calculator is initialized
    When I input the string "//|\n1|2|3|4"
    Then the result should be 10

  Scenario: Negative numbers are not allowed
    Given the String Calculator is initialized
    When I input the string "-1,2"
    Then an exception should be thrown with message "negatives not allowed: [-1]"

  Scenario: Multiple negative numbers are not allowed
    Given the String Calculator is initialized
    When I input the string "-1,-2,3"
    Then an exception should be thrown with message "negatives not allowed: [-1, -2]"