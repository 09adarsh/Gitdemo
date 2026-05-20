Feature: Application Login


Background:
Given setup the entries from database
When launch the browser
And hit the url for banking domain

@SmokeTest
Scenario Outline: Admin Page default Login
Given User is on NetBanking Page
When  user login to application with Username "<username>" and Password "<password>"
Then Home Page is Displayed
And Cards are displayed
Examples:
|username|password|
|admin |abc1234|
|user | abc5678|
|credit card user |abc3737|

@Regression
Scenario: pratice page 
Given User is on pratice login page
When user is signing on login page
  | value              |
  | abcd               |
  | xyz                |
  | contact@gmail.com  |
  | 1234567890         |
Then Home Page is Displayed
And Cards are displayed



