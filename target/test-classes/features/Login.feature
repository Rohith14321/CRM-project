Feature: To verify login functionality  of CRM website

  @login
  Scenario Outline: Login with valid and invalid credentials
    Given user launches the CRM website
    Then user validates login page
    When user enters the "<email>" in emailfield
    And user enters the  "<password>" in passwordfield
    And user clicks the login buttonProducts
    Then user validates redirected page "<expected>"

    Examples:
      | email                            | password  | expected      |
      | tony.kiaqtechnologies@gmail.com  | uuswer    | invalid       |
      | tony.kiaqtechnologies@gmail.comm | Tony@1234 | invalid       |
      |                                  |           | Emptypassword |
      | tony.kiaqtechnologies@gmail.com  |           | Emptypass     |
      |                                  | Tony@1234 | Emptyemaill   |
      | tony.kiaqtechnologies@gmail.com  | 12345     | invalid       |
      | tony.kiaqtechnologies@gmail.com  | Tony@1234 | valid         |
