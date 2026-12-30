@DealPipeline
Feature: To verify the functionality of deals page
 Background:
  Given the user is logged in to the CRM application
  And the user is on the deal pipeline page

  @smoke
  Scenario Outline: To verify the page elements
   Then the page heading should be "Deal Pipeline"
   And the search box should have the placeholder "Search deals by name or company..."
   And the stage filter should show "All"
   And the "New Deal" button should be enabaled
   And the page size dropdown should show "Show 20"
   
   
   
   Scenario Outline: Verify table column headers
   And the deals table should have the following columns
   
   |DEAL NAME & COMPANY|
   |STAGE|
   |DEAL VALUE |
   |WIN PROBABILITY|
   |EXPECTED CLOSE|
   |ACTIONS|
  @deals  
  Scenario: To verify the functionality of deals module 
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

    
    Examples:
      | Customer    | DealName         | DealValue | Probability | CloseDate  | Notes               | ExpectedResult                  |
      |             | Website Project  | 50000     | 80          | 15-01-2027 | New website project | Customer is required            |
      | Hariharan A |                  | 50000     | 80          | 15-01-2027 | New webiste project | Deal Name * is required         |
      | Hariharan A | Website Project  | 50000     | 80          |            | New webiste project | Expected close date is required |
      | Ravi        | Software Upgrade |           | 50          | 30-01-2027 | Software upgrade    | Deal Value (₹)* is required     |
      | Ravi        | Software Upgrade | 25000     | 50          | 30-01-2027 | Software upgrade    | successfully                    |
 