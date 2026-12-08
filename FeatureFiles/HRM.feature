Feature: Orange HRM Add Employee
Background:
    Given user launches URL "http://orangehrm.qedgetech.com" Orange HRM application 
    When user enters username as "Admin" and password as "Qedge123!@#" 
    Then user clicks Login button
Scenario Outline: As Admin user I want to add multiple employees
	And user clicks on PIM menu
    And user clicks on Add Employee
    And user enters "<FirstName>" "<MiddleName>" "<LastName>"
    And user captures the Employee ID
    And user clicks on Save button
    Then user validates the Employee ID
    And user closes the browser
Examples:
   | FirstName | MiddleName | LastName |
   |John       | Peter      | Smith    |
   |David      | Paul       | Kumar    |
   |Mary       | Rose       | Thomas   |
 
    
