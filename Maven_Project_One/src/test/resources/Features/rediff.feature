Feature: To Verify the Registration Functionality of Rediff Site

  Scenario: To verify Registration Page is opened or not
    Scenario: To Verify Entered details is accepted or not
    Given User is on Rediff Home Page
    When User clicks on Create Account link
    Then User should be navigate to Registration Page
    When User enter full name
    When User enter Rediffmail id
    When User click on Check Availability button
    When User enter password
    When User enter Retype password
    When User select day from Date of Birth dropdown
    When User select month from Date of Birth dropdown
    When User select year from Date of Birth dropdown
    When User select female radio button
    When User select country from Country dropdown
    When User enter recovery email id
    When User enter mobile number
    When User click on Create my account button
Then All details should be entered successfully
