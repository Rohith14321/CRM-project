Feature: To verify the functionality of Pipeline Kanban page

  @Pipeline
  Scenario: To verify the functionality of Pipeline Kanban module
    Given user launches the CRM website and login
    And user clicks Pipeline kanban icon
    Then user validates pipeline kanban redirected page
    And user clicks New deal buton
    And user selects customer "<Customer>"
    And user enters deal name "<DealName>"
    And user enters probability "<Probability>"
    And user selects expected close date "<CloseDate>"
    And user enters notes "<Notes>"
    And user clicks save button
    Then opportunity should be created "<ExpectedResult>"

    # Then user validates pipeline kanban redirected page
    Examples:
      | Customer    | DealName         | DealValue | Probability | CloseDate  | Notes               | ExpectedResult                  |
      |             | Website Project  | 50000     | 80          | 15-01-2027 | New website project | Customer is required            |
      | Hariharan A |                  | 50000     | 80          | 15-01-2027 | New webiste project | Deal Name * is required         |
      | Hariharan A | Website Project  | 50000     | 80          |            | New webiste project | Expected close date is required |
      | Ravi        | Software Upgrade |           | 50          | 30-01-2027 | Software upgrade    | Deal Value (₹)* is required     |
      | Ravi        | Software Upgrade | 25000     | 50          | 30-01-2027 | Software upgrade    | successfully                    |
