@CrossReference
Feature: Cross Reference Get

  Scenario: 1 Cross reference with NY State for Claim Type P for TC-98913 
    Given I read testdata for the test case "TC395"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Cross reference with NY State for Claim Type P for TC-98913 
    Given I read testdata for the test case "TC396"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    
  