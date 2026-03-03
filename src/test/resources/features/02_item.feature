Feature: Item Management Feature
This feature is to implement user login functionality

Scenario: Add an Item
Given User is on login page
And User enters Credentials
| username | password |
| standard_user| secret_sauce |
When User add Item
| itemname |
| Sauce Labs Backpack |
Then Item should be added to cart page