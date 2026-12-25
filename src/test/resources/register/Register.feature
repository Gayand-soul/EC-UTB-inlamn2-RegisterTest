Feature: Register a user account
  As a basketball supporter
  I want to register an account with Basketball England
  So that I can become a member

  Background:
    Given I am on the registration page

  Scenario: Create user - account is created
    When I fill in the form with valid details
    And I accept the terms and conditions
    And I submit the form
    Then my account is created

  Scenario: Create user - last name is missing
    When I fill in the form with valid details
    But I leave the last name empty
    And I accept the terms and conditions
    And I submit the form
    Then I see the error "Last Name is required" for the field "Surname"

  Scenario: Create user - passwords do not match
    When I fill in the form with valid details
    But I retype the password as "Different123"
    And I accept the terms and conditions
    And I submit the form
    Then I see the error "Password did not match" for the field "ConfirmPassword"

  Scenario: Create user - terms and conditions are not accepted
    When I fill in the form with valid details
    And I submit the form
    Then I see the error "You must confirm that you have read and accepted our Terms and Conditions" for the field "TermsAccept"