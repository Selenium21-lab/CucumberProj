@PhaseOne
Feature: Tasks CRUD Management 

#Background gets executed before each scenarios, this will be executed after before hooks
Background: User Login
Given User is logged in

@SmokeTest
Scenario: Create a new Tasks
When User create a new Tasks

@SmokeTest
Scenario: View a Tasks
When User view Tasks details

@RegressionTest
Scenario: Delete a Tasks
When User delete a Tasks