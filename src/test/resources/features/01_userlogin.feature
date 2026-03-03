Feature: User Login Function
This feature is to implement user login functionality

#Scenario: Valid Login
#Given User is on login page
#When User enters Credentials
#Then Should display list page


#Scenario: Valid Login
#Given User is on login page
#When User enters "standard_user" and "secret_sauce"
#Then Should display list page


Scenario Outline: Valid Login
Given User is on login page
When User enters "<username>" and "<password>"
Then Should display list page

Examples:
| username | password |
| standard_user | secret_sauce |
| visual_user | secret_sauce |


Scenario: Invalid Login
Given User is on login page
When User enters "standard_user1" and "secret_sauce1"
Then Should display error message