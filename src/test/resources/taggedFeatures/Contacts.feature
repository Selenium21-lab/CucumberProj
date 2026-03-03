@PhaseTwo
Feature: Contacts CRUD Management 

@SmokeTest
Scenario: Create a new Contact
Given User is logged in
When User create a new Contact
@SmokeTest @RegressionTest
Scenario: View a Contact
Given User is logged in
When User view Contact details
@RegressionTest
Scenario: Delete a Contact
Given User is logged in
When User delete a Contact