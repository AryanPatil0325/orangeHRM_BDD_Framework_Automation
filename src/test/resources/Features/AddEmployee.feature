Feature: Adding new employee

@AddEmp
Scenario: Adding a new employee
Given User is on Login Page
When I enter "<username>" and "<password>"
Then Login is successful
Then user navigates to PIM 
And Click on add employee
And enters full name
And enter employee id
And clicks on create login details button
And enter username
And selects status 
And enters password
And re-enters password in confirm password field
And clicks on save button
Then user is added successfully

Examples:
| username	| password |
|  Admin	| admin123 |
