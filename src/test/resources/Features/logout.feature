@Logout
Feature: Logout Functionality
Scenario Outline: Logout after successfull Login
Given User is on Login Page
When I enter "<username>" and "<password>"
Then Login is successful
When User clicks on Profile Dropdown
And Clicks on Logout
Then Logout successful

Examples:
| username	| password |
|  Admin	| admin123 |

