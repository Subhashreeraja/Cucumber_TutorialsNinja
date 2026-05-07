Feature: Login functionality for TutorialsNinja

  @ValidLogin
  Scenario Outline: Login with valid credentials
    Given User is on the Home page of TutorialsNinja
    And User clicks on My Account link
    And User clicks on Login option
    When User enters email as "<email>"
    And User enters password as "<password>"
    And User clicks on Login button
    Then User should be logged in successfully

    Examples:
      | email              | password |
      | priya123@gmail.com | Sow@911! |

  @InvalidLogin
  Scenario Outline: Login with invalid credentials
    Given User is on the Home page of TutorialsNinja
    And User clicks on My Account link
    And User clicks on Login option
    When User enters email as "<email>"
    And User enters password as "<password>"
    And User clicks on Login button
    Then User should see an error message "Warning: No match for E-Mail Address and/or Password."

    Examples:
      | email               | password  |
      | wronguser@gmail.com | Sow@911!  |
      | priya123@gmail.com  | wrongpass |
      |                     |           |