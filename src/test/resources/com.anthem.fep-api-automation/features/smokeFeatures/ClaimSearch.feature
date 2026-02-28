@ClaimSearch
Feature: Claim search Details

  Scenario: 1 Claim Search with ClaimNumber and DispositionCode for TC-98845
    Given I read testdata for the test case "TC347"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Claim Search with ClaimNumber and Npi for TC-98846 
    Given I read testdata for the test case "TC348"
    Given I setup basepath for "Claim Search"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Claim Search API"
    Then I verify the Status Code of the API against "200"
    
