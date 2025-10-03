Feature: JQuery Datepicker

  Scenario: Booking an appointment selecting day 15 in the current month
    Given the user opens the Datepicker page
    When the user selects day "15" in the current month
    Then the input should contain "10/15/2025"

  Scenario: Selecting a specific date in the next month
    Given the user opens the Datepicker page
    When the user selects day "10" in the next month
    Then the input should contain "11/10/2025"

  Scenario: Validation of blocked input field
    Given the user opens the Datepicker page
    When the user tries to manually type "12/25/2025"
    Then the datepicker should not allow manual typing
