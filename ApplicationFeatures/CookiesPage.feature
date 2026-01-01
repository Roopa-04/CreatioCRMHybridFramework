Feature: cookies feature in Create your CRM application
  As a user, whenever user going to log in into Creatio CRM application,
	 cookies pop-up should be displayed with multiple options 
	We want to validate all those options as part of this feature.  

  Background: Intialize all pages
    Given Initialize all page classes

  Scenario: Verify Cookies popup is displayed.
    Given Launch the application
    Then Verify the cookies pop-up is displayed

  Scenario Outline: Verify Cookies popup content
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    And Verify the cookies pop-up content <message>

    Examples:
      | message                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
      | We may use cookies and similar technologies to collect information about the ways you interact with and use the website, to support and enhance features and functionality, to monitor performance, to personalize content and experiences, for marketing and analytics, and for other lawful purposes. We also may share information about your use of our site with our social media, advertising and analytics partners who may combine it with other information that you’ve provided to them or that they’ve collected from your use of their services. Please, see more details on the "About" tab |

  Scenario: Verify Cookies popup Logos.
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    And Verify cookies pop-up logos

  Scenario: Verify Cookies popup Selection buttons
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    And Verify cookies pop-up selection buttons

  Scenario: Verify Cookies popup preferences switch buttons
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    And Verify cookies pop-up preferences switch buttons

  Scenario: Verify Cookies popup expanded view
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    And Verify show details link is available
    When User clicks on show details link
    Then Verify the cookies pop-up expanded view

  Scenario: Verify allow all cookies functionality
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "allow all" button
    Then Cookies pop-up should be closed

  Scenario: Verify deny  cookies functionality
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "deny" button
    Then Cookies pop-up should be closed

  Scenario: Verify sign-up link functionality
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "allow all" button
    Then Cookies pop-up should be closed
    And Login page should be displayed
    When User clicks on Sign Up link
    Then Verify Sign Up page is displayed

  Scenario: Verify social media links in Login Page
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "allow all" button
    Then Cookies pop-up should be closed
    And Login page should be displayed
    And Social media links should be displayed

  Scenario: Verify  forgort password link in Login Page
    Given Launch the application
    Then Verify the cookies pop-up is displayed
    When User clicks on "allow all" button
    Then Cookies pop-up should be closed
    And Login page should be displayed
    When User enters "roopa.thammaiah6@gmail.com" in the email field
    And User clicks on Forgot your password link
    Then Verify Reset Password page is displayed
    
    
