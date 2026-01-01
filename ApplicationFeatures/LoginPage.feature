Feature: Login feature in Creatio CRM application
	As a user, I want to use this feature file to validate all the scenarios related to 
	the Creatio CRM application login page. 

  Background: Intialize all pages
    Given Initialize all page classes

  Scenario Outline: Verify Login Functionality.
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "allow all" button
    Then Cookies pop-up should be closed
    And Login page should be displayed
    When User enters valid <Username> and <Password>
    And Click on Login button
    Then Application landing page should be displayed

    Examples:
      | Username                   | Password    |
      | roopa.thammaiah6@gmail.com | Creatio@123 |

  Scenario Outline: Verify Logout Functionality.
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "allow all" button
    Then Cookies pop-up should be closed
    And Login page should be displayed
    When User enters valid <Username> and <Password>
    And Click on Login button
    Then Application landing page should be displayed
    When User clicks on user profile icon
    And User clicks on Logout button
    Then User should be logged out successfully and Login page should be displayed

    Examples:
      | Username                   | Password    |
      | roopa.thammaiah6@gmail.com | Creatio@123 |
