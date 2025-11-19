@Login
Feature: Login Functionality in OrangeHRM

@LoginSucc
Scenario Outline: Login with valid credentials
Given User is on Login Page
When I enter "<username>" and "<password>"
Then Login is successful

Examples:
| username	| password |
|  Admin	| admin123 |
#|  admin	| Admin123 |